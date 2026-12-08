import java.io.*;
import java.util.*;
class Animal1 {
    void sound() {
        System.out.println("Animal makes sound");
    }
}
class Dog extends Animal1 {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}
public class Animal{
    public static void main(String[] args) {
        Animal1 a = new Dog();
        a.sound();
    }
}
