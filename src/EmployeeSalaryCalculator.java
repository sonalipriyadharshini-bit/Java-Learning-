
import java.util.Scanner;
class Employee1 {
    String name;
    Employee1(String name) {
        this.name = name;
    }
    double calculateSalary() {
        return 0;
    }
    void displaySalary() {
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: Rs." + calculateSalary());
    }
}
class PermanentEmployee extends Employee1 {
    double monthlySalary;
    PermanentEmployee(String name, double monthlySalary) {
        super(name);
        this.monthlySalary = monthlySalary;
    }
    @Override
    double calculateSalary() {
        return monthlySalary;
    }
}
class ContractEmployee extends Employee1 {
    int workingDays;
    double dailyRate;
    ContractEmployee(String name, int workingDays, double dailyRate) {
        super(name);
        this.workingDays = workingDays;
        this.dailyRate = dailyRate;
    }
    @Override
    double calculateSalary() {
        return workingDays * dailyRate;
    }
}
class PartTimeEmployee extends Employee1 {
    int workingHours;
    double hourlyRate;
    PartTimeEmployee(String name, int workingHours, double hourlyRate) {
        super(name);
        this.workingHours = workingHours;
        this.hourlyRate = hourlyRate;
    }
    @Override
    double calculateSalary() {
        return workingHours * hourlyRate;
    }
}
public class EmployeeSalaryCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Employee Salary Calculator");
        System.out.println("\nChoose Employee Type:");
        System.out.println("1. Permanent Employee");
        System.out.println("2. Contract Employee");
        System.out.println("3. Part-Time Employee");
        System.out.print("\nEnter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter employee name: ");
        String name = sc.nextLine();
        Employee1 employee = null;
        switch (choice) {
            case 1:
                System.out.print("Enter monthly salary: ");
                double monthlySalary = sc.nextDouble();
                employee = new PermanentEmployee(name, monthlySalary);
                break;
            case 2:
                System.out.print("Enter working days: ");
                int days = sc.nextInt();
                System.out.print("Enter daily rate: ");
                double dailyRate = sc.nextDouble();
                employee = new ContractEmployee(name, days, dailyRate);
                break;
            case 3:
                System.out.print("Enter working hours: ");
                int hours = sc.nextInt();
                System.out.print("Enter hourly rate: ");
                double hourlyRate = sc.nextDouble();
                employee = new PartTimeEmployee(name, hours, hourlyRate);
                break;
            default:
                System.out.println("Invalid employee type!");
        }
        if (employee != null) {
            employee.displaySalary();
        }
        sc.close();
    }
}
