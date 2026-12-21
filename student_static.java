     
class student_static {

    static String college = "ABC College"; // Static variable

    final int rollNo = 101; // Final variable

    static {
        System.out.println("Static block executed");
    }

    static void displayCollege() { // Static method
        System.out.println("College: " + college);
    }

    void display() {
        System.out.println("Roll Number: " + rollNo);
    }

    public static void main(String[] args) {

          displayCollege();

        student_static s1 = new student_static();

        s1.display();
    }
}
