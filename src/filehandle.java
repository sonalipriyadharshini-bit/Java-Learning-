import java.io.*;
import java.util.*;
public class filehandle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter Student Name: ");
            String StudName = sc.nextLine();
            System.out.print("Enter Roll Number: ");
            int rollno = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Department: ");
            String dept = sc.nextLine();
            System.out.print("Enter Mark: ");
            int mark = sc.nextInt();
            File file = new File("student.txt");
            if (file.createNewFile()) {
                System.out.println("File created successfully");
            } else {
                System.out.println("File already exists");
            }
            FileWriter fw = new FileWriter(file);
            fw.write("Student Details:\n");
            fw.write("Student Name: " + StudName + "\n");
            fw.write("Roll No: " + rollno + "\n");
            fw.write("Department: " + dept + "\n");
            fw.write("Mark: " + mark + "\n");
            fw.close();
            System.out.println("Student details saved successfully!");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        } finally {
            sc.close();
        }
    }
}
