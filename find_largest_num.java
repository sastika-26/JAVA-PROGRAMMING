import java.util.Scanner;
public class find_largest_num {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter 1st number");
        int a = sc.nextInt();
        System.out.println("Enter 2nd number");
        int b = sc.nextInt();
        if(a>b){
            System.out.println(" a is large");
        } else {
            System.out.println(" b is large");
        }
        sc.close();

    }
    
}
