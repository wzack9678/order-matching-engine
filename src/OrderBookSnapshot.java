import java.util.List;

public class OrderBookSnapshot {
    List<Order> buyOrders;
    List<Order> sellOrders;

    public OrderBookSnapshot(List<Order> buyOrders,
                             List<Order> sellOrders) {
        this.buyOrders = buyOrders;
        this.sellOrders = sellOrders;
    }

    public List<Order> getBuyOrders() {
        return buyOrders;
    }

    public List<Order> getSellOrders() {
        return sellOrders;
    }
}
