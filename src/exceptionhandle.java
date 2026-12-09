import java.io.*;
import java.util.*;
public class exceptionhandle {
    public static void main(String[] args){
        int arr[] = {10,20,30,40,50};
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("Enter index:");
            int index = sc.nextInt();
            System.out.println("Element:" + arr[index]);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Error: Array index doesn't exist ");
        }
        finally{
            System.out.println("Program successfully executed!");
        }
    }
}
