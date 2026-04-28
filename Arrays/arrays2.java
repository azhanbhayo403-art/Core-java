package Arrays;
import java.util.Scanner;

public class arrays2 {
    public static void main(String[] args) {

        System.out.println("Enter how much numbers you wanted to add in array :");
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int numbers[] = new int[size];
        int sum = 0;

        for(int i = 0 ; i<size;i++){
            numbers[i] = sc.nextInt();
        }

        System.out.println("showing all the values of an array...");
        for(int x = 0 ; x<size;x++){
            System.out.println("The array length is = " + numbers.length + " and the value at index " + x + " is: " + numbers[x]);
        }
        //print array in reverse elements

        for(int z = numbers.length-1 ; z>=0 ;z--){
            System.out.println(numbers[z]);

        }
        //for sum of an array
        for(int s = 0;s<numbers.length;s++){
             sum = numbers[s] + sum;
             
        }
        System.out.println("the sum os all the values in an array is " + sum);

        //searching a number from an array
        System.out.println("enter the value to find in the array ");

        Scanner search = new Scanner(System.in);
        int find = search.nextInt();

          for(int v = 0;v<numbers.length-1;v++){
            if (numbers[v] == find){
                System.out.println("The value "+find+ "is found in index "+v);
            }
            else{
                System.out.println("No "+find+" found in index "+v);
            }
             
        }
    
    }
}
