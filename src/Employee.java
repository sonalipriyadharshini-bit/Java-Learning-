import java.io.*;
import java.util.*;
class Employee {
    String name;
    double salary;
    void displayEmployee() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}
class Manager extends Employee {
    String department;
    void displayManager() {
        displayEmployee();
        System.out.println("Department: " + department);
    }
    public static void main(String[] args) {
        Manager m = new Manager();
        m.name = "Sonali";
        m.salary = 30000;
        m.department = "IT";
        m.displayManager();

    }
}
