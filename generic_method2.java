public class generic_method2 {
    public static<T,U> void display(T name, U age){
        System.out.println("Student name: "+ name);
        System.out.println("Student age: "+age);
    }
    public static void main(String[] args) {
        display("gojo",28);
        display("nanami",32);
        display("yuji",23);
        display("suguru",28);
        
    }
    
}
