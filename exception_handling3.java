
import java.util.Scanner;
public class exception_handling3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        try {
            System.out.println("program started!");
            int s = 0;
            int b = 0;
            
            try {
                System.out.print("Enter employee salary : ");
                s = sc.nextInt();
                System.out.print("enter bonus amount : ");
                b = sc.nextInt();     
            } catch (Exception e) {

                System.out.println("invalid input");
                throw e;

            }
            int final_salary = s + b;
            System.out.println("final salary : " + final_salary);
            
        } catch (Exception e) {
            System.out.println("invalid employee details");


        }
        System.out.println("Program completed ");
        sc.close();
        
    
}
    
}
