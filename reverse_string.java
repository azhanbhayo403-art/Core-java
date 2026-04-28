import java.util.*;
public class reverse_string {
    public static void main(String[] args) {
        System.out.println("Enter the string to be reversed ");
        Scanner sc = new Scanner(System.in);
        String words = sc.nextLine();
        System.out.println();
        System.out.println(words);
        String[] word = words.split(" ");

    
    
        for(int i = word.length - 1; i>=0;i--){
            System.out.println(word[i]);

        }


    }
}
