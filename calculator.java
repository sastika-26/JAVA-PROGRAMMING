import java.util.Scanner;
public class calculator {
    double num1;
    double num2;
    // Constructor
    calculator(double a, double b) {
        num1 = a;
        num2 = b;
    }
    // Addition
    void add() {
        System.out.println("Addition: " + (num1 + num2));
    }
    // Subtraction
    void subtract() {
        System.out.println("Subtraction: " + (num1 - num2));
    }
    // Multiplication
    void multiply() {
        System.out.println("Multiplication: " + (num1 * num2));
    }
    // Division
    void divide() {
        if (num2 != 0) {
            System.out.println("Division: " + (num1 / num2));
        } else {
            System.out.println("Cannot divide by zero!");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter First Number: ");
        double a = sc.nextDouble();
        System.out.print("Enter Second Number: ");
        double b = sc.nextDouble();
        // Constructor Calling
        calculator c = new calculator(a, b);
        System.out.println("\n1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.print("Enter Your Choice: ");
        int choice = sc.nextInt();
        // Method Calling
        switch(choice) {
            case 1:
                c.add();
                break;
            case 2:
                c.subtract();
                break;
            case 3:
                c.multiply();
                break;
            case 4:
                c.divide();
                break;
            default:
                System.out.println("Invalid Choice!");
        }
        sc.close();
    }
}