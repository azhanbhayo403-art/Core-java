public class recursive_power {

    public static int pow(int p , int q){
        //base case
        if(q == 0){
            return 1;
        }
        //recursive case
        int x = pow(p , q - 1);
        //self work
        return x * p;


        
    }

    public static void main(String[] args) {
        System.out.println(pow(2, 3));
 }
    
}
