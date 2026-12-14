import java.util.Scanner;
public class matrix_multiplication {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter  no. of rows of matrix A: ");
        int rowA = sc.nextInt();
        System.out.println("Enter  no. of coloumns of matrix A: ");
        int colA = sc.nextInt();
        System.out.println("Enter  no. of rows  of matrix B: ");
        int rowB = sc.nextInt();
        System.out.println("Enter  no. of coloumns of matrix B: ");
        int colB = sc.nextInt();
        if(colA != colB){
            System.out.println("enter valid rows and coloumns!");
        }else{
            int[][] A = new  int[rowA][colA];
            int[][] B = new int[rowB][colB];
            int[][] C = new int[rowA][colB];
        //enter matrix A
        for(int i = 0;i<rowA;i++){
            for(int j = 0;j<colA;j++){
                A[i][j] = sc.nextInt();

            }
        }
        for(int i = 0;i<rowB;i++){
            for(int j = 0;j<colB;j++){
                B[i][j] = sc.nextInt();
            }
        }
        for(int i = 0;i<rowA;i++){
            for(int j = 0;j<colB;j++){
                C[i][j] = 0;
                for(int k = 0 ;k<rowB;k++){
                    C[i][j] += A[i][k] * B[k][j];

                }
            }
            
        }
        System.out.println("The matrix multiplication is:");
        for(int i = 0;i<rowA;i++){
            for(int j =0;j<colB;j++){
                System.out.print(C[i][j] + " ");
            }
            System.out.println();
            }


    }
    sc.close();
        

    }
    
}
