import java.util.Scanner;
public class matrix_transpose {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no. of rows:");
        int rows = sc.nextInt();
        System.out.println("enter no. of coloumns:");
        int cols = sc.nextInt();
        int[][] A = new int[rows][cols];
        int[][] transpose = new int[cols][rows];
        System.out.println("enter matrix elements:");
        for(int i = 0;i<rows;i++){
            for(int j = 0;j<cols;j++){
                A[i][j] = sc.nextInt();
            }
        }
        for(int i = 0;i<rows;i++){
            for(int j = 0;j<cols;j++){
                transpose[j][i] = A[i][j];
            }
        }
        System.out.println("transpose of A:");
        for(int i = 0;i<rows;i++){
            for(int j = 0;j<cols;j++){
                System.out.print(transpose[j][i] + " ");
            }
            System.out.println();
        }
        sc.close();

    }
    
}
