package StockManagement;

import java.util.ArrayList;
import java.util.List;

public class StockPortfolio {
    List<Stock> stocks = new ArrayList<>();

    public void addStock(Stock stock) {
        stocks.add(stock);
    }

    public void printReport() {
        double total = 0;
        System.out.println("----- STOCK REPORT -----");
        for (Stock s : stocks) {
            double value = s.getValue();
            System.out.println(s.name + " Value = " + value);
            total += value;
        }
        System.out.println("Total Portfolio Value = " + total);
    }
}
