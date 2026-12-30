import java.util.*;
class Students{
    int id;
    String name;
    int marks;
    Students(int id,String name,int marks){
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
}
class NameComparator implements Comparator<Students>{
    public int compare(Students s1,Students s2){
        return s1.name.compareTo(s2.name);
    }
}
public class comparatorclass {
    public static void main(String[] args) {
        ArrayList<Students> std = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number students : ");
        int n = sc.nextInt();
        for(int i = 0; i < n; i++){
            System.out.print("ID : ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("NAME : ");
            String name = sc.nextLine();
            System.out.print("MARK : ");
            int marks = sc.nextInt();
            std.add(new Students(id,name,marks));
        }
        Collections.sort(std,new NameComparator());
        System.out.println("Students sorted by marks:");
        for(Students s : std){
            System.out.println(s.id + " " + s.name + " " + s.marks);
        }
        sc.close();
    }
}


