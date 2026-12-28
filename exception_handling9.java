import java.util.Scanner;

public class exception_handling9 {

    static void divide(double a,double b)throws Exception{
        if(b==0){
            throw new Exception("cannot divided by zero");
        }
        System.out.println(a/b);
    }
    public static void main(String[] args){
        
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter num a:");
            double a = sc.nextDouble();
            System.out.print("Enter num b: ");
            double b = sc.nextDouble();
            try{
                divide(a,b);

                
            }catch(Exception e){
                System.out.println(e.getMessage());
            }

        }


    } 
    

