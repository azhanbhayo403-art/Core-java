public class recursion_factorial { 
    public static int factorial(int n){
           //Base case
        
        if(n == 0){
            return 1;
        }
        //sub problem recursion
        int sub_prob = factorial(n - 1);
        //self work
        int ans = n * sub_prob;
        return ans;




    } 
    public static void main(String[] args) {
        System.out.println(factorial(5));
      }
    
}
