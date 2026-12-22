import java.util.*;
public class RangePrime {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Initial number: ");
        int start = sc.nextInt();
        System.out.print("Enter the Ending number: ");
        int end = sc.nextInt();

        for(int i = Math.max(start, 2); i <= end; ++i){
            boolean is_prime = true;


            for(int j = 2; j*j <= i; ++j){
                if(i % j == 0){
                    is_prime = false;
                    break;
                }
            }

            if(is_prime){
                System.out.print(i + " ");
            }
        }

        sc.close();
    }
}
