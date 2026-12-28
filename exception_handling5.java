
import java.util.Scanner;
public class exception_handling5 {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);

        System.out.print("Enter account balance: ");
        double bal = sc.nextDouble();
        System.out.print("Enter withdrawal amount: ");
        double w = sc.nextDouble();
        if(w>bal || w<=0){
            throw new IllegalArgumentException("invalid withdraw amount");
        } 
        double final_balance = bal - w;
        System.out.println("total balnce after withdrawal: " +final_balance);
        sc.close();

        }
        


        
    }
    

