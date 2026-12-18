import java.util.Scanner;
public class employee_details {
    void employee_names(String name,int s){
        System.out.println("the employee name is:" + name);
        System.out.println("employee salary is:" +s);
        
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        employee_details ed = new employee_details();
        System.out.println("Enter employee names:");
        String name = sc.nextLine();
        System.out.println("enter salary:");
        int s = sc.nextInt(); 
        ed.employee_names(name,s);
        sc.close();

        


        
    }


    
}
