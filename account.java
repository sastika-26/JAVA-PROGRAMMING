import java.util.Scanner;
public class account {
    String name;
    long accnum;
    double balance;
    account(String n,long a,double b){
        name = n;
        accnum = a;
        balance = b;

    }
    void deposit(double amount){
        balance = balance + amount;
        System.out.println("total amount in wallet:"+balance);

    }
    void withdraw(double amount){
        if(amount<balance){
            balance = balance - amount;
            System.out.println("total balance after withdrawal:"+balance);
        }else{
            System.out.println("not suffecient balance!");
        }
    }
    void display(){
        System.out.println("account holder name:" + name);
        System.out.println("account number:"+accnum);
        System.out.println("balance in wallet:"+balance);
    }
        public static void main(String[] args){
            Scanner sc =  new Scanner(System.in);
            System.out.println("enter name:");
            String name = sc.nextLine();
            System.out.println("enter account number:");
            long accnum = sc.nextLong();
            System.out.println("enter account balance:");
            double balance = sc.nextDouble();
            account A = new account(name,accnum,balance);
            System.out.println("enter deposit ammount:");
            double damount = sc.nextDouble();
            A.deposit(damount);
            System.out.println("enter withdraw ammount:");
            double wamount = sc.nextDouble();
            A.withdraw(wamount);
            A.display();
            sc.close();

        }
    }
    

