import java.util.List;

public interface OrderBook {
    List<Trade> match(Order order);

    OrderBookSnapshot snapshot();
}
