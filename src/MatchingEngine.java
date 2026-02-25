import java.util.*;

public class MatchingEngine {
    private final Map<String, OrderBook> books = new HashMap<>();

    private final List<Trade> executedTrades = new ArrayList<>();


    //void processOrder(Order order);

    public void processOrder(Order order) {
        OrderBook book = books.computeIfAbsent(
                order.symbol,
                s -> new OrderBook()
        );

        List<Trade> trades = book.match(order);
        executedTrades.addAll(trades);
    }

    //List<Trade> getExecutedTrades();

    public List<Trade> getExecutedTrades() {
        return new ArrayList<>(executedTrades);
    }

    //OrderBookSnapshot getOrderBook(String symbol);

    public OrderBookSnapshot getOrderBook(String symbol) {
        OrderBook book = books.get(symbol);
        if (book == null) {
            return new OrderBookSnapshot(
                    Collections.emptyList(),
                    Collections.emptyList()
            );
        }
        return book.snapshot();
    }
}
