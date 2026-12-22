import java.util.*;
public class ReverseNum {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int number = sc.nextInt();
        int reverse = 0;

        while(number != 0){
            int remainder = number % 10;
            reverse = (reverse * 10) + remainder;
            number /= 10;
        }

        System.out.println("Reversed number: "+ reverse);
        sc.close();
    }
}
