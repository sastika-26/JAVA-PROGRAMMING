import java.util.Scanner;
public class oddevenC {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number ");
        int num = sc.nextInt();
        String odd_even = (num%2 == 0)? "even" : "odd";
        System.out.println(odd_even);
        sc.close();
    }
    
}
