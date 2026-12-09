
import java.util.Scanner;
class Vehicle {
    String vehicleNumber;
    int rentalDuration;
    int rentalRate;
    Vehicle(String vehicleNumber, int rentalDuration) {
        this.vehicleNumber = vehicleNumber;
        this.rentalDuration = rentalDuration;
    }
    double calculateRental() {
        return rentalDuration * rentalRate;
    }
    void displayDetails() {
        System.out.println("\n----- Rental Details -----");
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Rental Duration: " + rentalDuration + " days");
        System.out.println("Rental Rate per Day: Rs." + rentalRate);
        System.out.println("Total Rental Fare: Rs." + calculateRental());
    }
}
class Car extends Vehicle {
    Car(String vehicleNumber, int rentalDuration) {
        super(vehicleNumber, rentalDuration);
        rentalRate = 1500;
    }
}
class Bike extends Vehicle {
    Bike(String vehicleNumber, int rentalDuration) {
        super(vehicleNumber, rentalDuration);
        rentalRate = 500;
    }
}
class Truck extends Vehicle {
    Truck(String vehicleNumber, int rentalDuration) {
        super(vehicleNumber, rentalDuration);
        rentalRate = 3000;
    }
}
public class VehicleRental {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Vehicle Rental Service!");
        System.out.println("\nChoose your vehicle:");
        System.out.println("1. Car");
        System.out.println("2. Bike");
        System.out.println("3. Truck");
        System.out.print("\nEnter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter vehicle number: ");
        String number = sc.nextLine();
        System.out.print("Enter rental duration (in days): ");
        int days = sc.nextInt();
        if (days <= 0) {
            System.out.println("Please enter a valid rental duration.");
        } else {
            Vehicle vehicle = null;
            switch (choice) {
                case 1:
                    vehicle = new Car(number, days);
                    break;
                case 2:
                    vehicle = new Bike(number, days);
                    break;
                case 3:
                    vehicle = new Truck(number, days);
                    break;
                default:
                    System.out.println("Invalid vehicle choice!");
            }
            if (vehicle != null) {
                vehicle.displayDetails();
            }
        }
        sc.close();
    }
}
