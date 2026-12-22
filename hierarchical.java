class  food {
    void display(){
        System.out.println("eat healthy!");
    }   
}
class pizza extends food{
    void unhealthy(){
        System.out.println("pizza is not healthy!");
    }
}
class nut extends food{
    void healthy(){
        System.out.println("nuts are helthier!");
    }
}
public class hierarchical{
    public static void main(String[] args){
        pizza p = new pizza();
        nut n =  new nut();
        p.display();
        p.unhealthy();
        n.display();
        n.healthy();
    } 
}