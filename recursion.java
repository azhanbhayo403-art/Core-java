public class recursion {
    public static void print_rev(int n){
        //base case
        if(n == 1){
            System.out.println(1);
            return;
        }
        //sub prob
        print_rev(n - 1);
        //self work
        System.out.println(n);
        
    }
    public static void main(String[] args) {
        print_rev(3);
    
}}
