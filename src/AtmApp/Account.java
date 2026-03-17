package AtmApp;

public class Account {
    private String acc_num;
    private String username;
    private String pin;
    private int balance;
    private boolean isAdmin;

    Account(String acc_num,String username,String pin,Boolean admin){
        this.acc_num=acc_num;
        this.username = username;
        this.pin=pin;
        this.balance=0;
        this.isAdmin=admin;
    }

    public String getAcc_num() {
        return this.acc_num;
    }
    public String getUsername(){
        return this.username;
    }

    public String getPin(){
        return pin;
    }
    public void setPin(String pin){
        this.pin=pin;
    }
    public int getBalance(){
        return balance;
    }
    public void setBalance(int bal){
        this.balance=bal;
    }
    public boolean isAdmin(){
        return this.isAdmin;
    }
}
