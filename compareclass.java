
import java.util.*;

class Student implements Comparable<Student> {
    int id;
    String name;
    int mark;

    Student(int id, String name, int mark) {
        this.id = id;
        this.name = name;
        this.mark = mark;
    }

    @Override
    public int compareTo(Student s) {
        return Integer.compare(this.mark, s.mark);
    }
}

public class compareclass {
    public static void main(String[] args) {

        ArrayList<Student> std = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of students:");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            System.out.print("ID: ");
            int id = sc.nextInt();

            sc.nextLine();

            System.out.print("NAME: ");
            String name = sc.nextLine();

            System.out.print("MARK: ");
            int mark = sc.nextInt();

            std.add(new Student(id, name, mark));
        }

        Collections.sort(std);

        System.out.println("\nStudents sorted by marks:");

        for (Student s : std) {
            System.out.println(
                s.id + " " + s.name + " " + s.mark
            );
        }

        sc.close();
    }
}
