import java.util.Scanner;
public class purchase {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter purchase amount");
        double amount = sc.nextDouble();
        System.out.println("Enter membership status (Premium/Regular)");
        String status = sc.nextLine();
        sc.nextLine();
        if(5000 <= amount){
            if(status == "Premium"){
                double premiumdiscount = ((amount)*(0.02));
                double premium_customer = amount - premiumdiscount;
                System.out.println("Total amount: " + (premium_customer));
            } else {
                if(status == "Regular"){
                double regulardiscount = ((amount)*(0.01));
                double regular_customer = amount - regulardiscount;
                System.out.println("Total amount: " + (regular_customer));
            }
        else{
            if(amount >=2000){
                double discount = ((amount)*(0.05));
                double normal_customer = amount - discount;
                System.out.println("Total amount : " + (normal_customer));
            }else{
                System.out.println("Total amount: " + amount);
            }
        }
    }
}
sc.close();
}
}
