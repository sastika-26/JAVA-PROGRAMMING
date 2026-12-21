import java.util.Scanner;

public class BankAccount {

    private int accountNo;
    private String name;
    protected double balance;
    public String bankName = "SBI Bank";
    String branch = "Chennai"; // Default modifier

    // Constructor using this keyword
    BankAccount(int accountNo, String name, double balance) {
        this.accountNo = accountNo;
        this.name = name;
        this.balance = balance;
    }

    // Getter method
    public double getBalance() {
        return balance;
    }

    // Setter method
    public void setBalance(double balance) {
        if(balance >= 0) {
            this.balance = balance;
        }
    }

    // Deposit method
    public void deposit(double amount) {
        if(amount > 0) {
            balance = balance + amount;
            System.out.println("Deposit successful");
        }
        else {
            System.out.println("Invalid amount");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if(amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawal successful");
        }
        else {
            System.out.println("Invalid amount");
        }
    }

    // Display method
    public void display() {
        System.out.println("Account No: " + accountNo);
        System.out.println("Name: " + name);
        System.out.println("Bank: " + bankName);
        System.out.println("Branch: " + branch);
        System.out.println("Balance: " + balance);
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Number: ");
        int acc = sc.nextInt();

        System.out.print("Enter Name: ");
        String name = sc.next();

        System.out.print("Enter Balance: ");
        double bal = sc.nextDouble();

        BankAccount b1 = new BankAccount(acc, name, bal);

        b1.display();

        System.out.print("Enter Deposit Amount: ");
        double dep = sc.nextDouble();
        b1.deposit(dep);

        System.out.print("Enter Withdraw Amount: ");
        double wit = sc.nextDouble();
        b1.withdraw(wit);

        System.out.println("Final Balance: " + b1.getBalance());

        sc.close();
    }
}