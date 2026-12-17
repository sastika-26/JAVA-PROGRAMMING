public class task1 {
    String studentname;
    int rollnum;
    double mark;

    void student(){
        System.out.println("name: " + studentname);
        System.out.println("roll number: " + rollnum);
        System.out.println("mark: " + mark);


    }
    public static void main(String[] args){
        task1 s1 = new task1();
        s1.studentname = "gojo satoru";
        s1.rollnum = 123; 
        s1.mark = 99.9;
        s1.student();
    }
    
}
