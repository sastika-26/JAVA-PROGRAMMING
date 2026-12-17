public class variable_declaration_method {
    static void display(int a){
        a = 100;
        System.out.println("inside method:" + a);

    }
    public static void main(String[] args) {
        int x = 1;
        System.out.println("before method:" + x);
        display(x);
        System.out.println("after method:" + x);
        
    }
    
}
