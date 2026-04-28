public class selection_sort {

    public static void print(int arr[]){
        for(int j = 0;j<arr.length;j++){
            System.out.println(arr[j]);
        }
    }
    public static void main(String[] args) {
    int arr[] = {4,3,1,2};
    int n = arr.length;
    //let initilize the first sorted part that have to be on index 0
    for(int i = 0;i<n-1;i++){
        int min_index = i;
        for(int j = i+1 ; j<n;j++){
            if(arr[j] < arr[min_index]){
                min_index = j;
            }}
            int temp = arr[i];
            arr[i] = arr[min_index];
            arr[min_index] = temp;
    
        
    }
    print(arr);
            
        }}
            
        
    
    

    

