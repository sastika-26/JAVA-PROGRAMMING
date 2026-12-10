import java.util.Scanner;

public class EBbill {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter units: ");
        Double units = sc.nextDouble();
        Double amount;
        if(units <= 0){
            System.out.println("Invalid");
        }else if(units <= 100){
            amount = (units*1.5);
            System.out.println("bill =" + (amount));
        }else if (units <= 200){
            amount=(units*2.5);
            System.out.println("bill =" + (amount) );
        }else if (units <= 300){
            amount = (units*3.5);
            System.out.println("bill =" + (amount));

        }else {
            amount = (units*5);
            System.out.println("bill =" + (amount));
        }
        sc.close();
    }

    
}
