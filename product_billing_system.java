import java.util.Scanner;
import java.util.InputMismatchException;

public class product_billing_system {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter product price: ");
            double price = sc.nextDouble();

            System.out.print("Enter quantity: ");
            int quantity = sc.nextInt();

            if (price <= 0) {
                throw new IllegalArgumentException("Price must be greater than zero!");
            }

            if (quantity < 0) {
                throw new IllegalArgumentException("Quantity cannot be negative!");
            }

            if (quantity == 0) {
                System.out.println(
                    "Please select at least one product!");
            } else {
                double total = price * quantity;
                System.out.println("Total amount: Rs." + total);
            }
        }
        catch (InputMismatchException e) {
            System.out.println("Invalid input! Enter numbers only.");
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}