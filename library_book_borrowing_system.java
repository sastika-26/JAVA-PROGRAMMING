import java.util.Scanner;

// Custom Exception
class BooksNotAvailableException extends Exception {

    BooksNotAvailableException(String message) {
        super(message);
    }
}

public class library_book_borrowing_system{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int availableBooks = 30;

        try {
            System.out.println("Available books: " + availableBooks);

            System.out.print("Enter number of books required: ");
            int quantity = sc.nextInt();

            if (quantity <= 0) {
                throw new IllegalArgumentException(
                    "Quantity must be greater than zero!");
            }

            if (quantity > availableBooks) {
                throw new BooksNotAvailableException(
                    "Requested books are not available!");
            }

            availableBooks = availableBooks - quantity;

            System.out.println("Books borrowed successfully!");
            System.out.println("Remaining books: " + availableBooks);
        }

        catch (BooksNotAvailableException e) {
            System.out.println(e.getMessage());
        }

        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}