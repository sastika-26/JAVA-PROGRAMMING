
import java.util.Scanner;
public class exception_handling6 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("enter a password:");
        String n = sc.nextLine();
        if(n.length() < 8){
            throw new IllegalArgumentException("password must contain atleast 8 characters");
        }
        System.out.println("Password accepted");
        sc.close();
        
    }
    
    
}
