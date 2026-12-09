import java.util.Scanner;
public class ifstatement{
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter your marks");
        int marks = sc.nextInt();
        if(marks >= 35){
            System.out.println("result: " + ("pass"));
            if (marks >= 90){
                System.out.println("Passed with distinction");
            } else{
                System.out.println("Not passed with distinction");
            }
        } else {
            System.out.println("result: " + "fail");
        }
        System.out.println("Still need improvement");
        sc.close();
        }
            

}

    

