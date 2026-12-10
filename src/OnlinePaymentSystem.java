
import java.util.Scanner;
abstract class Payment {
    double amount;
    double balance;
    Payment(double amount, double balance) {
        this.amount = amount;
        this.balance = balance;
    }
    void makePayment() {
        if (amount <= 0) {
            System.out.println("Invalid payment amount!");
        } else if (amount > balance) {
            System.out.println("Insufficient balance!");
            System.out.println("Available Balance: Rs." + balance);
        } else {
            processPayment();
            balance = balance - amount;
            System.out.println("Payment successful!");
            System.out.println("Paid Amount: Rs." + amount);
            System.out.println("Remaining Balance: Rs." + balance);
        }
    }
    abstract void processPayment();
}
class CreditCardPayment extends Payment {
    CreditCardPayment(double amount, double balance) {
        super(amount, balance);
    }
    @Override
    void processPayment() {
        System.out.println("Processing credit card payment...");
    }
}
class UPIPayment extends Payment {
    UPIPayment(double amount, double balance) {
        super(amount, balance);
    }
    @Override
    void processPayment() {
        System.out.println("Processing UPI payment...");
    }
}
class NetBankingPayment extends Payment {
    NetBankingPayment(double amount, double balance) {
        super(amount, balance);
    }
    @Override
    void processPayment() {
        System.out.println("Processing net banking payment...");
    }
}
public class OnlinePaymentSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 5000;
        System.out.println("Initial Account Balance: Rs." + balance);
        System.out.println("Choose Payment Method:");
        System.out.println("1. Credit Card");
        System.out.println("2. UPI");
        System.out.println("3. Net Banking");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        System.out.print("Enter payment amount: ");
        double amount = sc.nextDouble();
        Payment payment = null;
        switch (choice) {
            case 1:
                payment = new CreditCardPayment(amount, balance);
                break;
            case 2:
                payment = new UPIPayment(amount, balance);
                break;
            case 3:
                payment = new NetBankingPayment(amount, balance);
                break;
            default:
                System.out.println("Invalid payment method!");
        }
        if (payment != null) {
            payment.makePayment();
        }
        sc.close();
    }
}