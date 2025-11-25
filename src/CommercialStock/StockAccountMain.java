package CommercialStock;

public class StockAccountMain {
    public static void main(String[] args) {
        StockAccount acc = new StockAccount();

        acc.buy("TCS", 10);
        acc.buy("INFY", 15);
        acc.sell("TCS", 5);

        acc.printReport();
    }
}
