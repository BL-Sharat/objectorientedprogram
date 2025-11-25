package CommercialStock;

import java.time.LocalDateTime;

public class CompanyShares {
    public String symbol;
    public int shares;
    public LocalDateTime dateTime;

    public CompanyShares(String symbol, int shares) {
        this.symbol = symbol;
        this.shares = shares;
        this.dateTime = LocalDateTime.now();
    }
}
