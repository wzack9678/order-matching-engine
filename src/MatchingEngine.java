import java.util.*;

public class MatchingEngine {
    private final Map<String, PQOrderBook> books = new HashMap<>();

    private final List<Trade> executedTrades = new ArrayList<>();


    //void processOrder(Order order);

    public void processOrder(Order order) {
        PQOrderBook book = books.computeIfAbsent(
                order.symbol,
                s -> new PQOrderBook()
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
        PQOrderBook book = books.get(symbol);
        if (book == null) {
            return new OrderBookSnapshot(
                    Collections.emptyList(),
                    Collections.emptyList()
            );
        }
        return book.snapshot();
    }
}
