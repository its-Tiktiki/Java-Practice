package cls;

import java.util.Scanner;
public class BubbleSort {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of elements of the array: ");
        int n = input.nextInt();

        int[] unsorted_arr = new int[n];

        for(int i = 0; i < n; ++i){
            System.out.print("Enter value of unsorted_arr["+i+"] = ");
            unsorted_arr[i] = input.nextInt();
        }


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
