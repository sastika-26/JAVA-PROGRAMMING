import java.util.Scanner;
class fibonacci {
    static int fib(int n){
        if(n == 0){
            return 0;
        }
        if(n == 1){
            return 1;
        }
        return fib(n - 1)+fib(n - 2);

        
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number:");
        int num = sc.nextInt();
        System.out.println("factorial of a number:");
        int result = fib(num);
        System.out.println(result);
        for (int i = 0;i<num ;i++) {
            System.out.print(fib(i) + " ");
            
            
        }
        sc.close();

        
    }

    
}
