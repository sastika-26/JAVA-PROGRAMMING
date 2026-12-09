import java.util.Scanner;
public class largest_of_3num {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter 1st num");
        int a = sc.nextInt();
        System.out.println("Enter 2nd num");
        int b = sc.nextInt();
        System.out.println("Enter 3rd num");
        int c = sc.nextInt();
        if(a>b){
            if(a>c){
                System.out.println("a is large");
            }
        } else if(b>c){
            System.out.println("b is large");
        } else {
            System.out.println("c is large");
        }
        sc.close();
    }
}
