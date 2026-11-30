package cls;

import java.util.Scanner;
public class Factorial {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        long fact = 1;

        if(n < 0){
            System.out.println("Invalid input.");
        }
        for(int i = 2; i <= n; ++i){
            fact *= i;
        }

        System.out.print("Factorical of the " + n +" elecment is = ");
        System.out.print( fact);

    } 
}
