import java.util.*;
import java.util.function.Supplier;

public class MatchingEngine {
    private final Map<String, OrderBook> books = new HashMap<>();

    private final List<Trade> executedTrades = new ArrayList<>();

    private final Supplier<OrderBook> orderBookFactory;

    public MatchingEngine(Supplier<OrderBook> orderBookFactory) {
        this.orderBookFactory = orderBookFactory;
    }

    //void processOrder(Order order);

    public void processOrder(Order order) {
        OrderBook book = books.computeIfAbsent(
                order.symbol,
                s -> orderBookFactory.get()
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
