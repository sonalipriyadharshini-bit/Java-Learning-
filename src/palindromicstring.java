import java.io.*;
import java.util.*;
public class palindromicstring {
    public static void main(String[] args){
        String str = "malayalam";
        StringBuilder sb = new StringBuilder(str);
        String rev = sb.reverse().toString();
        if(str.equals(rev)){
            System.out.println("It is a palindrome");
        }
        else{
            System.out.println("It is not a palindrome");
        }
    }
}
