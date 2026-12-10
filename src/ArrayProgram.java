import java.util.Arrays;
import java.util.Scanner;
public class ArrayProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] marks = new int[5];
        System.out.println("Enter 5 Student Marks:");
        for (int i = 0; i < marks.length; i++) {
            marks[i] = sc.nextInt();
        }
        System.out.println("\nStudent Marks:");
        System.out.println(Arrays.toString(marks));
        Arrays.sort(marks);
        System.out.println("\nSorted Marks:");
        System.out.println(Arrays.toString(marks));
        System.out.print("\nEnter mark to search: ");
        int search = sc.nextInt();
        int result = Arrays.binarySearch(marks, search);
        if (result >= 0) {
            System.out.println("Mark found at index: " + result);
        } else {
            System.out.println("Mark not found");
        }
        int[][] studentMarks = {
                {80, 90, 85},
                {70, 75, 80},
                {90, 95, 92}
        };
        System.out.println("\n2D Array - Student Marks:");
        for (int i = 0; i < studentMarks.length; i++) {
            for (int j = 0; j < studentMarks[i].length; j++) {
                System.out.print(studentMarks[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
