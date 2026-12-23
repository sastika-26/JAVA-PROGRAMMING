abstract class upi{
    int amount;
    String mode;
    upi(int amount,String mode){
        this.amount = amount;
        this.mode = mode; 
    } 
    abstract void payment();
}
class network extends upi{
    network(){
        super(5000,"upi");

    }
    void payment(){
        System.out.println("network availabilty check!");
        System.out.println(amount+" transferred");
        System.out.println("payment via "+ mode);
        System.out.println("payment successfull!");
    }

}
class creditcard extends upi{
    creditcard(){
        super(1000,"credit card");
    }
    void payment(){
        System.out.println("enter the account number");
        System.out.println(amount + " transferred");
        System.out.println("payment via "+ mode);
        System.out.println("payment successfull!");

    }
}
public class payment{
    public static void main(String[] args) {
         upi u = new network();
         upi u1 = new creditcard();
         u.payment();
         u1.payment();
        
    }
}