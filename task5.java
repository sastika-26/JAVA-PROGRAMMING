class vehicle{
    void start(){
    System.out.println("vehicles are the mode of transport");
    }
}
class car extends vehicle{
    @Override
    void start(){
        System.out.println("car sound cause noise pollution!");
    }
}
class bike extends vehicle{
    @Override
    void start(){
        System.out.println("bike horns create noise pollution!");
    }
}
class bus extends vehicle{
    @Override
    void start(){
        System.out.println("bus noise create noise pollution!");
    }
}
public class task5{
    public static void main(String[] args) {
        vehicle v = new vehicle();
        car c = new car();
        bus b = new bus();
        bike bk = new bike();
        v.start();
        c.start();
        b.start();
        bk.start();
        
    }
}