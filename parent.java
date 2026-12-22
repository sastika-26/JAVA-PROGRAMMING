class fruit {
    String name = "Mango";  
}
class juice extends fruit{
    String name = "apple juice";
    void display(){
        System.out.println(name);
        System.out.println(super.name);
    }
}
public class parent{
    public static void main(String[] args) {
        juice c = new juice();
        c.display();
    }
}