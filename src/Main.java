////TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
//// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//public class Main {
//    public static void main(String[] args) {
//        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
//        // to see how IntelliJ IDEA suggests fixing it.
//        System.out.printf("Hello and welcome!");
//
//        for (int i = 1; i <= 5; i++) {
//            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
//            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
//            System.out.println("i = " + i);
//        }
//    }
//}

public class Main {

    public static void main(String[] args) {

        boolean useTreeMap = false;

        MatchingEngine engine = useTreeMap
                ? new MatchingEngine(TreeMapOrderBook::new)
                : new MatchingEngine(PQOrderBook::new);

        // ===== 下单顺序很重要（时间优先） =====
        engine.processOrder(
                new Order("B1", "AAPL", Side.BUY, 100.0, 10, 1)
        );

        engine.processOrder(
                new Order("B2", "AAPL", Side.BUY, 101.0, 5, 2)
        );

        engine.processOrder(
                new Order("S1", "AAPL", Side.SELL, 99.0, 8, 3)
        );

        engine.processOrder(
                new Order("S2", "AAPL", Side.SELL, 101.0, 10, 4)
        );

        // ===== 打印成交记录 =====
        System.out.println("===== EXECUTED TRADES =====");
        engine.getExecutedTrades().forEach(System.out::println);

        // ===== 打印订单簿快照 =====
        System.out.println("\n===== ORDER BOOK SNAPSHOT (AAPL) =====");
        OrderBookSnapshot snapshot = engine.getOrderBook("AAPL");

        System.out.println("BUY ORDERS:");
        snapshot.getBuyOrders().forEach(System.out::println);

        System.out.println("\nSELL ORDERS:");
        snapshot.getSellOrders().forEach(System.out::println);
    }
}