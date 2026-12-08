import java.io.*;
import java.util.*;
public class evenodd {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int i = sc.nextInt();
        if(i % 2 == 0){
            System.out.println(i + " is even");
        }
        else{
            System.out.println(i + " is odd");
        }

    }
}
