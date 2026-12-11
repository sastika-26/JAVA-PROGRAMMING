import java.util.Scanner;
public class amstrong_num {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter num:");
        int num = sc.nextInt();
        int n= num,temp=num,count=0,sum=0;
        if(n<1){
            System.out.println("not armstrong number");
        }else{
            do{
                count ++;
                temp = temp/10;
            }while(temp!=0);
                temp = n;
            while(temp!=0){
                int digit = temp%10;
                sum = sum + (int)Math.pow(digit,count);
                temp = temp/10;


            }
            if (sum == num){
                System.out.println("armstrong number");
            }else{
                System.out.println(" not armstrong number");

            }
        }
        
        sc.close();
    }
    
}
