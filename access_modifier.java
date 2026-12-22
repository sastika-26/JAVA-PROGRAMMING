public class access_modifier {
    private final int salary = 5000;
    int age = 30;
    protected String dept = "it";
    public String name = "gojo";

    public void display(){
        System.out.println(salary);
        System.out.println(age);
        System.out.println(dept);
        System.out.println(name);
    }
    public static void main(String[] args) {
        access_modifier a = new access_modifier();
        a.display();
        
    }
    
}
