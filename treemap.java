import java.util.TreeMap;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return id + " " + name + " " + salary;
    }
}

public class treemap {
    public static void main(String[] args) {

        TreeMap<Integer, Employee> map = new TreeMap<>();

        map.put(103, new Employee(103, "Arun", 25000));
        map.put(101, new Employee(101, "Priya", 30000));
        map.put(102, new Employee(102, "Kumar", 28000));

        System.out.println("Employee Details:");

        for (Integer id : map.keySet()) {
            System.out.println(map.get(id));
        }
    }
}