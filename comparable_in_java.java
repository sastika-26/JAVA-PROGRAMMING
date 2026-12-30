
import java.util.*;

class Student implements Comparable<Student> {
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public int compareTo(Student s) {
        return Integer.compare(this.marks, s.marks);
    }
}

public class comparable_in_java {
    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(1, "sam", 90));
        students.add(new Student(2, "ram", 70));
        students.add(new Student(3, "gam", 80));
        students.add(new Student(4, "dam", 60));

        Collections.sort(students);

        System.out.println("After sorting:");

        for (Student s : students) {
            System.out.println(
                s.id + "  " + s.name + "  " + s.marks
            );
        }
    }
}
