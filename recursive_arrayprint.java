public class recursive_arrayprint {

    public static void print_arr(int arr[] , int index){
        //base case 
        if(index == arr.length){
            return;
        }


        //self work

        System.out.println(arr[index]);
        //recursive case
        print_arr( arr , index+1);
}
 public static void print_arr(int arr[]){
     int arr[] = {1,2,3,4,5};
     print_arr(arr , 0);


     }
    
}
