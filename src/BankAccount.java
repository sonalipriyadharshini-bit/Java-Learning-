import java.io.*;
import java.util.*;
public class BankAccount {
    private double balance;
    public void setBalance(double amount) {
        balance = amount;

    }
    public double getBalance() {
        return balance;

    }
    public void deposit(double amount) {
        if(amount > 0) {
            balance = balance + amount;

        }
    }
    public static void main(String[] args) {
        BankAccount acc = new BankAccount();
        acc.balance = 5000;
        acc.deposit(1000);
        System.out.println("Balance: " + acc.balance);

    }
}
