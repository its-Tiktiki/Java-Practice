import java.util.*;

public class TriangleArea {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int a, b, c;
        System.out.print("Enter the value of a: ");
        a = sc.nextInt();
        System.out.print("Enter the value of b: ");
        b = sc.nextInt();
        System.out.print("Enter the value of c: ");
        c = sc.nextInt();

        if((a+b > c) && (b + c > a) && (a + c > b)){
            int s = (a+b+c) / 2;
            double area = Math.sqrt(s*(s-a)*(s-b)*(s-c));
            System.out.println("Area of the triangle is "+area);
        }else{
            System.out.println("Triangle cannot be formed.");
        }

        sc.close();
    }
    
}
