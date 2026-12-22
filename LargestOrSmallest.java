import java.util.*;
public class LargestOrSmallest {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        int a = sc.nextInt();
        System.out.print("Enter the second number: ");
        int b = sc.nextInt();
        System.out.print("Enter the third number: ");
        int c = sc.nextInt();

        System.out.print("Do you wanna check big or small number? Enter \"big\" or \"small\": ");
        String name = sc.next();

        if(name.equalsIgnoreCase("big")){
            Largest(a, b, c);
        }
        else{
            Smallest(a, b, c);
        }

        sc.close();
    }

    static void Largest(int a, int b, int c){

        if(a > b && a > c){
            System.out.println("Largest Number is "+ a);
        }
        else if(b > c){
            System.out.println("Largest Number is "+ b);
        }
        else{
            System.out.println("Largest Number is "+ c);
        }
    }

    static void Smallest(int a, int b, int c){
        if(a < b && a < c){
            System.out.println("Smallest Number is "+ a);
        }
        else if(b < c){
            System.out.println("Smallest Number is "+ b);
        }
        else{
            System.out.println("Smallest Number is "+ c);
        }
    }
}
