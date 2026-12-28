import java.util.Scanner; 
class invalidException extends Exception{
    invalidException(String message){
        super(message);
    }
}
public class exception_handling11{
    static void check(double withdrawl,double balance) throws invalidException{
        if(withdrawl<=0){
            throw new invalidException("Inavlid withdrawl amount");
        }
        if(withdrawl>balance){
            throw new invalidException("invalid balance");
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a withdrawl amount:");
        double withdrawl=sc.nextDouble();
        System.out.print("enter a balance amount:");
        double balance=sc.nextDouble();
        try{
            System.out.println("-----program started----");
            check(withdrawl,balance);
            balance=balance-withdrawl;
            System.out.println("Withdrawal successful!");
            System.out.println("Remaining balance: " + balance);
        }
        catch(invalidException i){
            System.out.println("Error: " + i.getMessage());
        }
        System.out.println("---Program completed-----");

    }
    
    
}
