package Arrays;
import java.util.*;
public class arrays {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter how many numbers you want's to add in the array.");
       int size = sc.nextInt();
       int numbers[] = new int[size];

       System.out.println("Add the values..");

       for(int i = 0;i<size;i++){
        numbers[i] = sc.nextInt();


       }
       System.out.println("you had given these values....");
       for(int x = 0;x<size;x++){
        System.out.println(numbers[x]);
       } 

       System.out.println("Enter the value you want to search: ");
       int find = sc.nextInt();
       boolean found = false;
       
       for (int t = 0; t < size; t++) {
           if (numbers[t] == find) {
               System.out.println("The value " + find + " is found at index " + t + ".");
               found = true;
               break; // Optional: stops after finding the first match
           }
       }
       
       if (!found) {
           System.out.println("The value " + find + " was not found in the array.");
       }
       

    }
}
