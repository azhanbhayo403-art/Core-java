public class recursive_fibbanoci {
    public static int fib(int n){
        //base case
        if(n == 0){
            return 0; // 0 1 1 2 3 5 8  
        }
        if(n == 1){
            return 1;
        }

        //sub problem
        int prev = fib(n-1);
        int prevPrev = fib(n - 2);

        //self work 
         return prev + prevPrev;
    }
     public static void main(String[] args) {
        System.out.println(fib(8));
     }

}