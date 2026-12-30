import java.util.*;
class employee implements Comparable<employee>{
    int id;
    String name;
    int salary;
    employee(int id, String name, int salary){
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public int compareTo(employee s){
        return this.salary - s.salary;
    }
}
public class emp {
    public static void main(String[] args) {
        ArrayList<employee> empy = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number employees : ");
        int n = sc.nextInt();
        for(int i = 0; i < n; i++){
            System.out.print("ID : ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("NAME : ");
            String name = sc.nextLine();
            System.out.print("SALARY : ");
            int salary = sc.nextInt();
            empy.add(new employee(id,name,salary));
        }
        Collections.sort(empy);
        System.out.println("employees sorted by salary:");
        for(employee s : empy){
            System.out.println(s.id + " " + s.name + " " + s.salary);
        }
        sc.close();
    }
}


