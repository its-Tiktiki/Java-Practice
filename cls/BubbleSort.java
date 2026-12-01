package cls;
public class BubbleSort {
    public static void main(String[] args) {

        int[] unsorted_arr ={1, 3, 8, 3, 2};
        int n = 5;

        for(int i = 0; i < n-1; ++i){
            for(int j = 0; j < n-i-1; ++j){
                if(unsorted_arr[j] > unsorted_arr[j+1]){
                    int temp = unsorted_arr[j];
                    unsorted_arr[j] = unsorted_arr[j+1];
                    unsorted_arr[j+1] = temp;
                }
            }
        }

        System.out.println("Sorted arrayy : ");
        for(int i = 0; i < n; ++i){
            System.out.print(unsorted_arr[i]+" ");
        }
    }
    
}
