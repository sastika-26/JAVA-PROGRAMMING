import java.util.Scanner;
public class exception_handling8 {
    static void checkage(int age)throws Exception{
        if(age <18){
            throw new Exception("Not eligible");

        }
        System.out.println("Eligible for registration");
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age: ");
        int a = sc.nextInt();
        try{
            checkage(a);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        sc.close();


    }
    
}
