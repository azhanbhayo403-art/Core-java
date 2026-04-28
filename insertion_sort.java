public class insertion_sort {

public static void print(int arr[]){
    for(int t = 0;t<arr.length;t++){
        System.out.println(arr[t]);
    }
}
    public static void main(String[] args) {

        int arr[] = {4,3,6,5,2,1};

        int n = arr.length;
        for(int i = 1;i<n;i++){
            int j = i;
            while (j>0 && arr[j]<arr[j-1]) {
                int temp = arr[j];
                arr[j] = arr[j - 1];
                arr[j - 1] = temp;
            
                j--;
                
            }

        }
        print(arr);





    }
    
}
