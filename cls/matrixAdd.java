package cls;
import java.util.Scanner;
class MatrixAdd{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int row = sc.nextInt();

        System.out.print("Enter number of columns: ");
        int col = sc.nextInt();

        int[][] matrix1 = new int[row][col];


        for(int i = 0; i < row; ++i){
            for(int j = 0; j < col; ++j){
                System.out.print("Enter value of matrix1["+i+"]["+j+"] = ");
                matrix1[i][j] = sc.nextInt();
            }
        }


        int[][] matrix2 = new int[row][col];

        for(int i = 0; i < row; ++i){
            for(int j = 0; j < col; ++j){
                System.out.print("Enter the value of matrix2["+i+"]["+j+"] = ");
                matrix2[i][j] = sc.nextInt();
            }
        }

        // sum


        System.out.println("New Array: ");
        int[][] addition = new int[row][col];
        for(int i = 0; i < row; ++i){
            for(int j = 0; j < col; ++j){
                addition[i][j] = matrix1[i][j] + matrix2[i][j];
                System.out.print(addition[i][j] + " ");
            }
            System.out.println();
        }
    }
}