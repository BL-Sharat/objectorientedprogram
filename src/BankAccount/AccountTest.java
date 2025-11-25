package BankAccount;

public class AccountTest {
    public static void main(String[] args) {
        Account acc = new Account(5000);
        acc.debit(2000);
        acc.debit(4000);
    }
}
