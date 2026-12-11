import java.util.Scanner;
public class amstrong_num {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter num:");
        int num = sc.nextInt();
        int n= num;
        int a,b,c,o;
        a = n%10;
        b = (n/10)%10;
        c = (n/10)/10;
        o= a^3 + b^3 + c^3;
        if(num==o){
            System.out.println("armstrong number");
        }else{
            System.out.println("not armstrong number");
        }
        sc.close();
    }
    
}
