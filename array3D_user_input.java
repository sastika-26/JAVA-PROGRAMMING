import java.util.Scanner;
public class array3D_user_input {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no. of sections:");
        int sections = sc.nextInt();
        System.out.println("enter no. of rows:");
        int rows = sc.nextInt();
        System.out.println("enter no. of cols:");
        int cols = sc.nextInt();
        int[][][] arr = new int[sections][rows][cols];

        System.out.println("enter array elements");
            
        for(int i = 0;i<sections;i++){
            for(int j = 0;j<rows;j++){
                for(int k = 0;k<cols;k++){
                    arr[i][j][k] = sc.nextInt();

                }
                System.out.println();
                


            }
            System.out.println();
        }
        System.out.println("printing array elements:");
        for(int i = 0;i<sections;i++){
            for(int j = 0;j<rows;j++){
                for(int k = 0;k<cols;k++){
                    System.out.print(arr[i][j][k] + " ");

                }
                System.out.println();
                


            }
            System.out.println();
        }
        sc.close();

        


    }
    }
    

