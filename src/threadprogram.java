import java.io.*;
import java.util.*;
public class threadprogram extends Thread {
    public void run() {
        for (int i = 0; i <= 4; i++) {
            System.out.println("Thread is running");
        }
    }
    public static void main(String[] args) {
        threadprogram t1 = new threadprogram();
        t1.start();
    }
}
