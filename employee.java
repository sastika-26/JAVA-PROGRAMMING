import java.util.Scanner;
public class employee {
    String ename;
    String edept;
    int esalary;
    employee(String n,String d,int s){
        ename = n;
        edept = d;
        esalary = s;

    }
    void details(){
        System.out.println("employee name:" + ename);
        System.out.println("employee department:" + edept);
        System.out.println("employee salary:" + esalary);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter employee name:");
        String ename = sc.nextLine();
        System.out.println("enter employee department:");
        String edept = sc.nextLine();
        System.out.println("enter employee salary:");
        int esalary = sc.nextInt();
        employee e1 = new employee(ename,edept,esalary);
        System.out.println("--employee details--");
        e1.details();
        sc.close();

    }


    
}
