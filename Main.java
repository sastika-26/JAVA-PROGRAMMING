import java.util.Scanner;

class Employee {
    String name;
    int employeeId, salary;

    Employee(String name, int employeeId, int salary) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }
}

class Manager extends Employee {
    int bonus;

    Manager(String name, int employeeId, int salary, int bonus) {
        super(name, employeeId, salary);
        this.bonus = bonus;
    }

    int calculateTotalSalary() {
        return salary + bonus;
    }

    void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Basic Salary: " + salary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + calculateTotalSalary());
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter employee ID: ");
        int id = sc.nextInt();

        System.out.print("Enter salary: ");
        int salary = sc.nextInt();

        System.out.print("Enter bonus: ");
        int bonus = sc.nextInt();

        Manager m = new Manager(name, id, salary, bonus);

        m.displayDetails();

        sc.close();
    }
}