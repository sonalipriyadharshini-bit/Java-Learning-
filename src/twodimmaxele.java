import java.util.*;
public class twodimmaxele{
    public static void main(String[] args) {
        int[][] arr = {
                {10, 50, 30},
                {40, 20, 60},
                {70, 80, 90}
        };
        int max = arr[0][0];
        for(int i = 0; i < arr.length; i++) {
            for(int j = 0; j < arr.length; j++) {
                if(arr[i][j] > max) {
                    max = arr[i][j];
                }
            }
        }
        System.out.println("Largest element: " + max);
    }
}