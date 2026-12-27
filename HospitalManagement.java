import java.util.Scanner;

class Patient {
    private int patientId;
    private String patientName;
    protected int age;
    String disease;

    Patient(int patientId, String patientName,
            int age, String disease) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.age = age;
        this.disease = disease;
    }

    public int getPatientId() {
        return patientId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void display() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + patientName);
        System.out.println("Age: " + age);
        System.out.println("Disease: " + disease);
    }
}

class Hospital extends Patient {

    private double bill;

    Hospital(int id, String name, int age,
             String disease, double bill) {

        super(id, name, age, disease);
        this.bill = bill;
    }

    public void calculateBill() {
        System.out.println("Hospital Bill: Rs." + bill);
    }

    @Override
    public void display() {
        super.display();
        calculateBill();
    }
}

public class HospitalManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Disease: ");
        String disease = sc.nextLine();

        System.out.print("Enter Bill Amount: ");
        double bill = sc.nextDouble();

        Hospital h = new Hospital(id, name, age, disease, bill);

        System.out.println("\n--- Patient Details ---");
        h.display();
    }
}