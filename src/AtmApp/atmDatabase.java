package AtmApp;

import java.util.ArrayList;
import java.util.List;

public class atmDatabase {
    private int atmBalance = 1000000;
    //HashMap<Account,Integer> db = new HashMap<>();
    atmDatabase() {
        addUser();
    }
    atmDatabase(int atmBalance){
        this.atmBalance = atmBalance;
    }

    public void setAtmBalance(int atmBalance) {
        this.atmBalance = atmBalance;
    }
    public int getAtmBalance(){
        return atmBalance;
    }
    List<Account> db = new ArrayList<>();
    public void addUser() {
        Account admin = new Account("12345", "Prawin", "1111",true);
        Account user2 = new Account("123457","narayanan","1234",false);
        db.add(admin);
        db.add(user2);
    }
    List<Transaction> transactions = new ArrayList<>();
    public void addTransaction(String type, int amount, String accountNumber) {
        Transaction t = new Transaction(type,amount,accountNumber);
        transactions.add(t);
    }
    public List<Transaction> getTransactions() {
        return transactions;
    }
}
