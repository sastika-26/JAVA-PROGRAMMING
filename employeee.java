class Employee {
    String employeeName;

    Employee(String employeeName) {
        this.employeeName = employeeName;
    }

    void calculateSalary() {
        System.out.println("Calculating Salary");
    }
}

class FullTimeEmployee extends Employee {
    double basicSalary, bonus;

    FullTimeEmployee(String employeeName, double basicSalary, double bonus) {
        super(employeeName);
        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }

    @Override
    void calculateSalary() {
        double total = basicSalary + bonus;

        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee Type: Full Time");
        System.out.println("Total Salary: " + total);
    }
}

class PartTimeEmployee extends Employee {
    double hoursWorked, hourlyRate;

    PartTimeEmployee(String employeeName, double hoursWorked, double hourlyRate) {
        super(employeeName);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    void calculateSalary() {
        double total = hoursWorked * hourlyRate;

        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee Type: Part Time");
        System.out.println("Total Salary: " + total);
    }
}

public class employeee {
    public static void main(String[] args) {

        Employee e1 = new FullTimeEmployee("Arun", 30000, 5000);
        Employee e2 = new PartTimeEmployee("Priya", 80, 200);

        e1.calculateSalary();

        System.out.println();

        e2.calculateSalary();
    }
}