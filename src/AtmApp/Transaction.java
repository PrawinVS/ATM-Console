package AtmApp;

public class Transaction {
    private String type; // deposit / withdraw
    private int amount;
    private String accountNumber;

    public Transaction(String type, int amount, String accountNumber) {
        this.type = type;
        this.amount = amount;
        this.accountNumber = accountNumber;
    }

    public String getType() {
        return type;
    }

    public int getAmount() {
        return amount;
    }

    public String getAccountNumber() {
        return accountNumber;
    }
}