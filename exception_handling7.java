import java.util.Scanner;
public class exception_handling7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a total quantity: ");
        int qty = sc.nextInt();
        System.out.print("Enter a price per product: ");
        int price = sc.nextInt();
        if(qty < 0){
            throw new IllegalArgumentException("Quantity must be greater than zero");

        }
        int total_price = qty * price;
        System.out.println("The total price: "+total_price);
        
    }
    
}
