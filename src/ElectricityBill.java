import java.io.*;
import java.util.*;
public class ElectricityBill {
    private double unitsConsumed;
    private double billAmount;
    private double addlcharge;
    public void setUnitsConsumed(double unitsConsumed) {
        if (unitsConsumed >= 0) {
            this.unitsConsumed = unitsConsumed;
        } else {
            System.out.println("Enter valid units");
        }
    }
    public double getUnitsConsumed() {
        return unitsConsumed;
    }
    public double getBillAmount() {
        return billAmount;
    }
    public void calculateBill() {
        billAmount = 0;
        addlcharge = 0;
        if (unitsConsumed <= 100) {
            billAmount = unitsConsumed * 1.50;
        }
        else if (unitsConsumed <= 200) {
            billAmount = (100 * 1.50) + (unitsConsumed - 100) * 2.50;
        }
        else if (unitsConsumed <= 300) {
            billAmount = (100 * 1.50) + (100 * 2.50) + (unitsConsumed - 200) * 4.00;
        }
        else {
            billAmount = (100 * 1.50) + (100 * 2.50) + (100 * 4.00) + (unitsConsumed - 300) * 6.00;
            addlcharge = billAmount * 0.05;
            billAmount = billAmount + addlcharge;
        }
    }
    public void display() {
        System.out.println("Electricity Bill Details");
        System.out.println("------------------------");
        System.out.println("Units Consumed: " + unitsConsumed);
        System.out.println("Additional Charges: " + addlcharge);
        System.out.println("Final Bill Amount: Rs." + billAmount);
    }
    public static void main(String[] args) {
        ElectricityBill eb = new ElectricityBill();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of units consumed: ");
        int n = sc.nextInt();
        eb.setUnitsConsumed(n);
        eb.calculateBill();
        eb.display();
    }
}
