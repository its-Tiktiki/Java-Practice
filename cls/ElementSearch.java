package cls;
import java.util.Scanner;

public class ElementSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int arr[] = {1, 2, 3, 4, 5, 6, 10};

        System.out.print("Enter the target value: ");
        int target = sc.nextInt();

        boolean found = false;

        for(int i = 0; i < arr.length; ++i){
            if(arr[i] == target){
                System.out.println("Target value found at index "+i);
                found = true;
                break;
            }
        }

        if(!found){
            System.out.println("Target not found!");
        }


    }
}
