import java.util.Scanner;
public class student {
    String name;
    int age;
    String department;
    student(String n,int a,String d){
        name = n;
        age = a;
        department = d;
    }
    void display(){
        System.out.println("name:"+ name);
        System.out.println("age:"+age);
        System.out.println("department:"+department);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter name:");
        String name=sc.nextLine();
        System.out.println("enter age:");
        int age=sc.nextInt();
        sc.nextLine();
        System.out.println("enter department:");
        String department=sc.nextLine();
        student s1=new student(name,age,department);
        s1.display();
        sc.close();


    }
    
}
