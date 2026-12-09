import java.util.Scanner;
public class vote_eligibility {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter your age");
        int age = sc.nextInt();
        System.out.println("whether citizen of india");
        boolean iscitizen = sc.nextBoolean();
        if(age >= 18 && iscitizen == true){
            System.out.println("Eligible to vote");
        } else {
            System.out.println("Not eligible to vote");
        }
        sc.close();
    }
    
}
