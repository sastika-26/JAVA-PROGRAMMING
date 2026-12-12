import java.util.Scanner;
public class for_user_input {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter array size:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("enter" + "numbers");
        for(int i = 0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Array elements are:");
        for(int i = 0;i<n;i++){
            System.out.println(arr[i]);
        }
        sc.close();

        

    }
    
}
