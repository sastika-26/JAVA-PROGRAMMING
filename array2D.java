import java.util.Scanner;
public  class array2D{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //get rows
        System.out.print("enter rows:");
        int rows = sc.nextInt();
        //get coloumn
        System.out.print("enter coloumns:");
        int cols = sc.nextInt();
        //create array
        int[][] arr = new int[rows][cols];
        //get array elements
        System.out.println("enter array elemens:");
        for(int i = 0;i<rows;i++){
            for(int j = 0;j<cols;j++){
                arr[i][j] = sc.nextInt();
            }
        } 
        //print array elements
        System.out.println("printing array elements:");
        for(int i = 0;i<rows;i++){
            for(int j = 0;j<cols;j++){
                System.out.print(arr[i][j] + " " );
                

            }
            System.out.println();
        }
        sc.close();
    }
}
