
import java.util.Scanner;

class InvalidWithdrawException extends Exception {
    InvalidWithdrawException(String message) {
        super(message);
    }
}

public class exception_handling10 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter account balance: ");
        double bal = sc.nextDouble();

        System.out.print("Enter withdrawal amount: ");
        double w = sc.nextDouble();

        try {
            if (w > bal || w <= 0) {
                throw new InvalidWithdrawException("Invalid withdraw amount");
            }

            double final_balance = bal - w;

            System.out.println(
                "Total balance after withdrawal: " + final_balance
            );

        } catch (InvalidWithdrawException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
