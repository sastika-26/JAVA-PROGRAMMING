import java.util.Scanner;
public class matrix_subtraction {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //get matrix dim
        System.out.println("enter rows:");
        int rows = sc.nextInt();
        System.out.println("enter cols:");
        int cols = sc.nextInt();
        //create 3 matrix
        int[][] A = new int[rows][cols];
        int[][] B = new int[rows][cols];
        int[][] C = new int[rows][cols];
        //get matrix elements
        System.out.println("enter 1st matrix elements:");
        for(int i = 0;i<rows;i++){
            for(int j = 0;j<cols;j++){
                A[i][j] = sc.nextInt();
            }
            System.out.println();
        }
        System.out.println("enter 2nd matrix elements:");
        for(int i = 0;i<rows;i++){
            for(int j = 0;j<cols;j++){
                B[i][j] = sc.nextInt();
            }
            System.out.println();
        }
        for(int i = 0;i<rows;i++){
            for(int j = 0;j<cols;j++){
                C[i][j] = A[i][j] - B[i][j]; 
            }
            System.out.println();
        }
        //print result matrix
        System.out.println("matrix subtraction:");
        for(int i = 0;i<rows;i++){
            for(int j = 0;j<cols;j++){
                System.out.print(C[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();

        
    } 
    
}
