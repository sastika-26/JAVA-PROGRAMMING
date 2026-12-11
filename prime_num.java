import java.util.Scanner;
public class prime_num {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number:");
        int num = sc.nextInt();
        int n = num;
        int count = 0;
        if(n <= 1){
            System.out.println("not prime");
        }
        for(int i=1;i<=n;i++){
            if(n%i==0){
                count++;
            }
        }if(count <=2){
            System.out.println("prime");
        }else{
            System.out.println("not prime");
        }
        sc.close();
    }
    
}
