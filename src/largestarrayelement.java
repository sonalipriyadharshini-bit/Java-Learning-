import java.io.*;
import java.util.*;
public class largestarrayelement {
    public static void main(String[] args){
        int arr[] = {10,20,50, 30,90,80};
        int max = arr[0];
        for(int i = 1; i < arr.length;i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        System.out.println("Largest Element is: " + max);
    }
}
