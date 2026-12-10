import java.util.Scanner;
public class StudentMarks {
    String name;
    int mark1, mark2, mark3;
    void getDetails(String n, int m1, int m2, int m3) {
        name = n;
        mark1 = m1;
        mark2 = m2;
        mark3 = m3;
    }
    int calculateTotal() {
        return mark1 + mark2 + mark3;
    }
    double calculateAverage(int total, int subjects) {
        return (double) total / subjects;
    }
    double calculateAverage(int m1, int m2, int m3) {
        return (m1 + m2 + m3) / 3.0;
    }
    static void displayCollege() {
        System.out.println("College: Mepco Engineering College");
    }
    void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Total Marks: " + calculateTotal());
        System.out.println("Average: " + calculateAverage(mark1, mark2, mark3));
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentMarks s1 = new StudentMarks();
        System.out.print("Enter Student Name: ");
        String name = sc.next();
        System.out.print("Enter 3 Marks: ");
        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();
        s1.getDetails(name, m1, m2, m3);
        displayCollege();
        s1.displayDetails();
        sc.close();
    }
}
