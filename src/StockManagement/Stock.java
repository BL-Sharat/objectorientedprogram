package StockManagement;

public class Stock {
    public String name;
    public int shares;
    public double price;

    public Stock(String name, int shares, double price) {
        this.name = name;
        this.shares = shares;
        this.price = price;
    }

    public double getValue() {
        return shares * price;
    }
}
