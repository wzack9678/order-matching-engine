import java.time.Instant;
import java.util.UUID;

public class Trade {

    private final String tradeId;
    private final String buyOrderId;
    private final String sellOrderId;
    private final double price;
    private final int quantity;
    private final Instant timestamp;

    public Trade(String buyOrderId,
                 String sellOrderId,
                 double price,
                 int quantity) {

        this.tradeId = UUID.randomUUID().toString();
        this.buyOrderId = buyOrderId;
        this.sellOrderId = sellOrderId;
        this.price = price;
        this.quantity = quantity;
        this.timestamp = Instant.now();
    }

    @Override
    public String toString() {
        return "Trade{" +
                "buyOrderId='" + buyOrderId + '\'' +
                ", sellOrderId='" + sellOrderId + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                ", ts=" + timestamp +
                '}';
    }
}