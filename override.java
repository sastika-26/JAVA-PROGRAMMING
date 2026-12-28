class animal{
    void sound(){
        System.out.println("shruthi sounds like an animal");
    }
}

class dog extends animal{
    @Override
    void sound(){
        System.out.println("shruthi barks!");
    }
}
public class override{
    public static void main(String[] args){
        //dynamic dispatch
        animal a = new dog();
        a.sound();
        
}
}
    