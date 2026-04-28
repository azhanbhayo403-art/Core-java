public class recursive_Sum {
    public static int sum(int n){
            //base case
            if(n>=0 && n<=9){
                return n;
            }


 //recursive case
            int a = sum(n / 10);

            return a + n%10;

 }
     public static void main(String[] args) {
        System.out.println(sum(1234));
        

        }

        
    }