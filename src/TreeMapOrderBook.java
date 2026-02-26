import java.util.*;

public class TreeMapOrderBook implements OrderBook {
    // BUY：高价优先
    private final TreeMap<Double, Deque<Order>> buyBook =
            new TreeMap<>(Comparator.reverseOrder());

    // SELL：低价优先
    private final TreeMap<Double, Deque<Order>> sellBook =
            new TreeMap<>();

    @Override
    public List<Trade> match(Order order) {
        List<Trade> trades = new ArrayList<>();

        if (order.side == Side.BUY) {
            matchBuy(order, trades);
        } else {
            matchSell(order, trades);
        }

        return trades;
    }

    private void matchBuy(Order buy, List<Trade> trades) {

        while (buy.remainingQuantity > 0 && !sellBook.isEmpty()) {

            double bestSellPrice = sellBook.firstKey();

            // 买价小于最低卖价，无法成交
            if (bestSellPrice > buy.price) {
                break;
            }

            Deque<Order> sellQueue = sellBook.get(bestSellPrice);
            Order sell = sellQueue.peekFirst();

            int tradeQty = Math.min(
                    buy.remainingQuantity,
                    sell.remainingQuantity
            );

            // maker 是 sell
            Trade trade = new Trade(
                    buy.orderId,
                    sell.orderId,
                    bestSellPrice,
                    tradeQty
            );

            trades.add(trade);

            buy.remainingQuantity -= tradeQty;
            sell.remainingQuantity -= tradeQty;

            if (sell.remainingQuantity == 0) {
                sellQueue.pollFirst();
            }

            if (sellQueue.isEmpty()) {
                sellBook.remove(bestSellPrice);
            }
        }

        if (buy.remainingQuantity > 0) {
            buyBook
                    .computeIfAbsent(buy.price, p -> new LinkedList<>())
                    .offerLast(buy);
        }
    }

    private void matchSell(Order sell, List<Trade> trades) {

        while (sell.remainingQuantity > 0 && !buyBook.isEmpty()) {

            double bestBuyPrice = buyBook.firstKey();

            // 卖价高于最高买价，无法成交
            if (bestBuyPrice < sell.price) {
                break;
            }

            Deque<Order> buyQueue = buyBook.get(bestBuyPrice);
            Order buy = buyQueue.peekFirst();

            int tradeQty = Math.min(
                    sell.remainingQuantity,
                    buy.remainingQuantity
            );

            // maker 是 buy
            Trade trade = new Trade(
                    buy.orderId,
                    sell.orderId,
                    bestBuyPrice,
                    tradeQty
            );

            trades.add(trade);

            sell.remainingQuantity -= tradeQty;
            buy.remainingQuantity -= tradeQty;

            if (buy.remainingQuantity == 0) {
                buyQueue.pollFirst();
            }

            if (buyQueue.isEmpty()) {
                buyBook.remove(bestBuyPrice);
            }
        }

        if (sell.remainingQuantity > 0) {
            sellBook
                    .computeIfAbsent(sell.price, p -> new LinkedList<>())
                    .offerLast(sell);
        }
    }

    @Override
    public OrderBookSnapshot snapshot() {

        List<Order> buys = new ArrayList<>();
        for (Map.Entry<Double, Deque<Order>> entry : buyBook.entrySet()) {
            buys.addAll(entry.getValue());
        }

        List<Order> sells = new ArrayList<>();
        for (Map.Entry<Double, Deque<Order>> entry : sellBook.entrySet()) {
            sells.addAll(entry.getValue());
        }

        return new OrderBookSnapshot(buys, sells);
    }
}
