import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class PQOrderBook implements OrderBook{
    private final PriorityQueue<Order> buyOrders =
            new PriorityQueue<>((o1, o2) -> {
                int priceCompare = Double.compare(o2.price, o1.price);
                if (priceCompare != 0) return priceCompare;
                return Long.compare(o1.timestamp, o2.timestamp);
            });

    // SELL: 最低价优先，同价时间早优先
    private final PriorityQueue<Order> sellOrders =
            new PriorityQueue<>((o1, o2) -> {
                int priceCompare = Double.compare(o1.price, o2.price);
                if (priceCompare != 0) return priceCompare;
                return Long.compare(o1.timestamp, o2.timestamp);
            });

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

        while (!sellOrders.isEmpty()
                && buy.remainingQuantity > 0
                && buy.price >= sellOrders.peek().price) {

            Order sell = sellOrders.peek();

            int tradeQty = Math.min(
                    buy.remainingQuantity,
                    sell.remainingQuantity
            );

            Trade trade = new Trade(
                    buy.orderId,
                    sell.orderId,
                    sell.price,   // maker price
                    tradeQty
            );

            trades.add(trade);

            buy.remainingQuantity -= tradeQty;
            sell.remainingQuantity -= tradeQty;

            if (sell.remainingQuantity == 0) {
                sellOrders.poll();
            }
        }

        if (buy.remainingQuantity > 0) {
            buyOrders.offer(buy);
        }
    }

    private void matchSell(Order sell, List<Trade> trades) {

        while (!buyOrders.isEmpty()
                && sell.remainingQuantity > 0
                && sell.price <= buyOrders.peek().price) {

            Order buy = buyOrders.peek();

            int tradeQty = Math.min(
                    sell.remainingQuantity,
                    buy.remainingQuantity
            );

            Trade trade = new Trade(
                    buy.orderId,
                    sell.orderId,
                    buy.price,
                    tradeQty
            );

            trades.add(trade);

            sell.remainingQuantity -= tradeQty;
            buy.remainingQuantity -= tradeQty;

            if (buy.remainingQuantity == 0) {
                buyOrders.poll();
            }
        }

        if (sell.remainingQuantity > 0) {
            sellOrders.offer(sell);
        }
    }

    public OrderBookSnapshot snapshot() {
        List<Order> buys = new ArrayList<>(buyOrders);
        List<Order> sells = new ArrayList<>(sellOrders);

        // 为了展示有序结果，再排序一次
        buys.sort((o1, o2) -> {
            int priceCompare = Double.compare(o2.price, o1.price);
            if (priceCompare != 0) return priceCompare;
            return Long.compare(o1.timestamp, o2.timestamp);
        });

        sells.sort((o1, o2) -> {
            int priceCompare = Double.compare(o1.price, o2.price);
            if (priceCompare != 0) return priceCompare;
            return Long.compare(o1.timestamp, o2.timestamp);
        });

        return new OrderBookSnapshot(buys, sells);
    }


}
