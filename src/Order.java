//public class Order {
//    long orderId;
//    String symbol;
//    Side side;
//    double price;
//    int quantity;
//    long timestamp;
//
//
//
//}

public class Order {

    String orderId;
    String symbol;
    Side side;
    double price;

    int quantity;          // 原始数量
    int remainingQuantity; // 剩余数量

    long timestamp;

    public Order(String orderId,
                 String symbol,
                 Side side,
                 double price,
                 int quantity,
                 long timestamp) {

        this.orderId = orderId;
        this.symbol = symbol;
        this.side = side;
        this.price = price;
        this.quantity = quantity;
        this.remainingQuantity = quantity;
        this.timestamp = timestamp;
    }

    public boolean isFilled() {
        return remainingQuantity == 0;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id='" + orderId + '\'' +
                ", side=" + side +
                ", price=" + price +
                ", remaining=" + remainingQuantity +
                ", ts=" + timestamp +
                '}';
    }
}
