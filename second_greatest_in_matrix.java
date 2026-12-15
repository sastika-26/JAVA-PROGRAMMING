import java.util.Scanner;
public class second_greatest_in_matrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter rows:");
        int rows = sc.nextInt();
        System.out.println("enter coloumns:");
        int cols = sc.nextInt();
        int[][] arr = new int[rows][cols];
        System.out.println("enter matrix elements");
        for(int i = 0;i<rows;i++){
            for(int j = 0;j<cols;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        int max = arr[0][0];
        for(int i = 0;i<rows;i++){
            for(int j = 0;j<cols;j++){
                if(arr[i][j]>max){
                    max = arr[i][j];
                }
            }
            
        } 
        
        System.out.println("the greatest element is: " + max);
        sc.close();

           
    }
    
}

    

