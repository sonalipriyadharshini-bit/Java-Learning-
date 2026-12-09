import java.util.*;
public class arraylist {
    public static void main(String[] args){
        ArrayList<String> students  = new ArrayList<>();
        System.out.println("Enter the number of students:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        for(int i = 0; i < n; i++){
            System.out.println("Enter the student name:");
            String name = sc.nextLine();
            students.add(name);
        }
        System.out.println("Students name: ");
        for(String names: students){
            System.out.println(names);
        }

    }
}
