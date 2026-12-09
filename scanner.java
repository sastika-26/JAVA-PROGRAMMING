import java.util.Scanner;
public class scanner {
    public static void main(String[] ags){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name:");
        String name = sc.nextLine();
        System.out.println("Enter your age:");
        int age = sc.nextInt();
        System.out.println("Enter your height:");
        float height = sc.nextFloat();
        System.out.println("Pass or Fail:");
        boolean pass = sc.nextBoolean();
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Height: " + height);
        System.out.println("Pass: " + pass);

        sc.close();
        

    }  
}
