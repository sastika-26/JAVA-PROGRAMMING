import java.util.Scanner;
class InvalidMarksException extends Exception{
    InvalidMarksException(String message){
        super (message);
    }
}
public class exception_handling12{
    static void marks(int m)throws InvalidMarksException{
        if(m<0 || m>100){
            throw new InvalidMarksException("Invalid marks");
        }
        if(m>35){
            System.out.println("pass");
        }else{
            System.out.println("fail");
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter mark: ");
        int m = sc.nextInt();
        try{
            marks(m);
            System.out.println("the mark is: "+m);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        sc.close();
    }


}
    

