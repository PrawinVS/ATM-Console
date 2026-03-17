package AtmApp;
import java.util.InputMismatchException;
import java.util.Scanner;
public class Display {
    Scanner input = new Scanner(System.in);
    private Account account;
    public void showUserMenu(atmDatabase database) {
        int option = 0;
        do {
            System.out.println("***** Welcome *****");
            System.out.println("Choose your option");
            System.out.println("1.Check balance");
            System.out.println("2.Withdraw");
            System.out.println("3.Deposit");
            System.out.println("4.Pin Change");
            System.out.println("5.Exit");
            boolean validOption = false;

            while (!validOption) {
                try {
                    option = input.nextInt();
                    validOption = true;
                } catch (InputMismatchException e) {
                    System.out.println("Invalid Input. Please Enter a valid input");
                    input.next(); // this is to clear the invalid input entered
                }
            }
            switch (option) {
                case 1:
                    System.out.println("Account Balance: " +account.getBalance());
                    break;
                case 2:
                    withdraw(database);
                    break;
                case 3:
                    deposit(database);
                    break;
                case 4:
                    pinChange();
                    break;
                case 5:
                    System.out.println("Thank you");
                    break;
                default:
                    System.out.println("Invalid Input");
                    break;
            }
        } while (option != 5);
    }
    public void showAdminMenu(atmDatabase database){
        int option = 0;
        do {
            System.out.println("***** Admin Menu *****");
            System.out.println("Choose your option");
            System.out.println("1.View all accounts");
            System.out.println("2.Deposit to ATM");
            System.out.println("3.View Transaction History");
            System.out.println("4.Exit");
            boolean validOption = false;

            while (!validOption) {
                try {
                    option = input.nextInt();
                    validOption = true;
                } catch (InputMismatchException e) {
                    System.out.println("Invalid Input. Please Enter a valid input");
                    input.next(); // this is to clear the invalid input entered
                }
            }
            switch (option) {
                case 1:
                    viewAccounts(database);
                    break;
                case 2:
                    depositToAtm(database);
                    break;
                case 3:
                    viewHistory(database);
                    break;
                case 4:
                    System.out.println("Thank you");
                    break;
                default:
                    System.out.println("Invalid Input");
                    break;
            }
        } while (option != 4);
    }
    public void viewAccounts(atmDatabase database){
        System.out.println("Account Number"+" | "+"Username");
        for(Account acc : database.db){
            System.out.print(acc.getAcc_num()+" | "+acc.getUsername());
            System.out.println();
        }
    }
    public void depositToAtm(atmDatabase database){
        System.out.println("Enter the Deposit(ATM) amount:");
        int amount = input.nextInt();
        database.setAtmBalance(database.getAtmBalance()+amount);
        System.out.println("ATM Balance: "+database.getAtmBalance());
        System.out.println("Amount added to ATM Successfully.");
    }
    public void viewHistory(atmDatabase database){
        System.out.println("----- Transaction History -----");
        System.out.println("Account Number |    Type    | Amount");
        for(Transaction t : database.getTransactions()){
            System.out.println(t.getAccountNumber() + " | " + t.getType() + " | " + t.getAmount());
        }
    }
    public void verifyUser(atmDatabase database){
        boolean isAdmin=false;
        boolean exitVerified = false;
        while(!exitVerified) {
            //verified = display.verifyUser(myDb);
            System.out.println("***** WELCOME *****");
            System.out.println("1.Admin");
            System.out.println("2.User");
            System.out.println("3.Exit");
            int userOption = input.nextInt();
            input.nextLine();
            if (userOption == 1) {
                isAdmin = initAdmin(database);
                if(isAdmin)showAdminMenu(database);
            }
            else if (userOption == 2) {
                if(initUser(database))showUserMenu(database);
            }
            else if(userOption==3)
                exitVerified=true;
            else
                System.out.println("Invalid Option...Try Again");
        }
    }
    public boolean initAdmin(atmDatabase database){
        System.out.println("Enter ATM PIN: ");
        String verifyPin = input.nextLine();
        for(Account acc : database.db){
            if(acc.getPin().equals(verifyPin) && acc.isAdmin()){
                this.account = acc;
                System.out.println("Admin Login Successfull");
                return true;
            }
        }
        System.out.println("Login Failed...Retry Again");
        return false;
    }
    public boolean initUser(atmDatabase database){
        System.out.println("Enter ATM PIN: ");
        String verifyPin = input.nextLine();
        for(Account acc : database.db){
            if(acc.getPin().equals(verifyPin)){
                this.account = acc;
                System.out.println("Login Successfull");
                return true;
            }
        }
        System.out.println("Login Failed...Retry Again");
        return false;
    }
    public void withdraw(atmDatabase database){
        boolean validWithdrawAmount = false;
        int withdrawAmount=0;
        try {
            System.out.println("Enter the amount:");
            withdrawAmount = input.nextInt();
        }catch(InputMismatchException e){
            System.out.println("Enter a valid amount");
            input.next();
        }
        if(withdrawAmount>database.getAtmBalance()){
            System.out.println("ATM has innsufficient balance");
        }
        else if (withdrawAmount > 0 && isValidAmount(withdrawAmount)&& withdrawAmount <= account.getBalance()) {
            account.setBalance(account.getBalance() - withdrawAmount);
            database.addTransaction("Withdraw", withdrawAmount, account.getAcc_num());
            System.out.println("Amount Withdrawn Successfull");
        } else if(withdrawAmount > account.getBalance()){
            System.out.println("Insufficient Balance");
        }
        else{
            System.out.println("Please enter a valid amount");
        }
        return;
    }
    public boolean isValidAmount(int amount){
        int valid = amount%500;
        valid = valid%200;
        valid = valid%100;
        if(valid==0)return true;
        return false;
    }

    public void deposit(atmDatabase database) {
        boolean validDepositAmount = false;
        int depositAmount = 0;
        while (!validDepositAmount) {
            System.out.println("Enter the amount:");
            try {
                depositAmount = input.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Enter a valid amount");
                input.next();
            }
            if (depositAmount > 0 && isValidAmount(depositAmount)) {
                account.setBalance(account.getBalance() + depositAmount);
                database.addTransaction("Deposit", depositAmount, account.getAcc_num());
                validDepositAmount = true;
            } else
                System.out.println("Please enter a valid amount");
        }
        return;
    }
    public void pinChange(){
        System.out.println("Enter new Pin:");
        String newPin = input.next();
        account.setPin(newPin);
        System.out.println("Pin Changed Succesfully");
    }
}
/*admin -> deposit,transaction list for that day
        user->pin change*/