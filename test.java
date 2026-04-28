public class test {
    public static void print_arr(int arr[]){
        for(int k = 0 ; k<arr.length; k++){
            System.out.println(arr[k]);
        }
    }
    public static void main(String[] args) {
        int arr[] = {7 , 8 , 3 ,1 ,2};
        int n = arr.length;
        for(int i = 1;i<n;i++){
            int j = i;
            while (j>0 && arr[j]<arr[j-1]) {
                int temp = arr[j];
                arr[j] = arr[j-1];
                arr[j-1] = temp;

                j--;
            }

        }

       
      
    print_arr(arr);
    }
}
