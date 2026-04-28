import java.util.*;;
public class Fibonacci_series {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int c = sc.nextInt();
        int a = 0;
        int b = 1;

        for(int x = 1; x<=c;x++){
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
            
            


        }
        
    }
}
