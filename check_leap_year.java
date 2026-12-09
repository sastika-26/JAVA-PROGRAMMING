import java.util.Scanner;
public class check_leap_year {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("enter a year");
        short year = sc.nextShort();
        if((year%4) == 0){
            System.out.println("Leap year");
        } else {
            System.out.println("Not a leap year");
        }
        sc.close();
    }
}
