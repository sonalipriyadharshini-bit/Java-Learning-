import java.io.*;
import java.util.*;
abstract class Shape1{
    abstract void calculateArea();
    void display() {
        System.out.println("Calculating Area");
    }
}
class Circle extends Shape1 {
    double radius = 5;
    void calculateArea() {
        double area = 3.14 * radius * radius;
        System.out.println("Circle Area: " + area);

    }
}
class Rectangle extends Shape1 {
    double length = 10;
    double width = 5;
    void calculateArea() {
        double area = length * width;
        System.out.println("Rectangle Area: " + area);
    }
}
public class shape {
    public static void main(String[] args) {
        Shape1 s1 = new Circle();
        Shape1 s2 = new Rectangle();
        s1.display();
        s1.calculateArea();
        s2.display();
        s2.calculateArea();

    }
}
