package Arrays;
import java.util.*;
public class twod_arrays {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Rows ");
        int rows = sc.nextInt();
        System.out.println("Columns ");
        int columns = sc.nextInt();

        int [][] numbers = new int[rows][columns];

        for(int i = 0;i<rows;i++){
            for(int j = 0;j<columns;j++){

                numbers[i][j] = sc.nextInt();

            }
        }
        System.out.println("-----------------------------------");
        for(int i = 0;i<rows;i++){
            for(int j = 0;j<columns;j++){
                System.out.println(numbers[i][j] + " ");
            }
            System.out.println();
        }
        int search = sc.nextInt();






        for(int i = 0;i<rows;i++){
            for(int j = 0;j<columns;j++){
                if(numbers[i][j] == search){
                    System.out.println("the values has been find on index  "+ i +" "+ j +".");
                }

            }
        }

    }
    
}
