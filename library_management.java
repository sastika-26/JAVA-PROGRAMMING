import java.util.Scanner;

class Book {
    private int bookId;
    private String bookName;
    protected boolean available = true;
    String author;

    Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public void display() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
    }
}

class Library extends Book {

    Library(int id, String name, String author) {
        super(id, name, author);
    }

    public void issueBook() {
        if (available) {
            available = false;
            System.out.println("Book Issued Successfully");
        } else {
            System.out.println("Book Already Issued");
        }
    }

    public void returnBook() {
        available = true;
        System.out.println("Book Returned Successfully");
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Available: " + available);
    }
}

public class library_management {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Book Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();

        Library lib = new Library(id, name, author);

        while (true) {
            System.out.println("\n1. Display Book");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    lib.display();
                    break;

                case 2:
                    lib.issueBook();
                    break;

                case 3:
                    lib.returnBook();
                    break;
                case 4:
                    System.out.println("Thank You");
                    return;
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}