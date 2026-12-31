public class generic_method {
    public static <T> void display(T value){
        System.out.println("value: "+value);
    }
    public static void main(String[] args){
        display(100);
        display("gojo");
        display(2.33);
        display('A');
    }
    
}
