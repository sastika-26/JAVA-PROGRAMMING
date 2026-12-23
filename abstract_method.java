abstract class food{
    //instance variable
    String foodname;
    //constructor
    food(String foodname){
        this.foodname = foodname;
    }
    //abstract method
    abstract void preparefood();
}
//child class
class pizza extends food{
    //constructor 
    pizza(){
        super("pizza");
    }
    void preparefood(){
        System.out.println("preparing food : "+foodname);
        System.out.println("adding cheese!");
        System.out.println(foodname+" ready ");
    }
} 
class burger extends food{
    //constructor
    burger(){
        super("burger");
    }
    @Override
    void preparefood(){
        System.out.println("preparing : " + foodname);
        System.out.println("adding veggies!");
        System.out.println(foodname + " ready!");
    }
}
public class abstract_method{
    public static void main(String[] args) {
        food f = new pizza();
        food f1 = new burger();
        f.preparefood();
        f1.preparefood();

    }
}