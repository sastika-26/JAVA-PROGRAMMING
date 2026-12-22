class birds {
    String words = "i love birds'❤️'";
    String breed;
    void display(){
        System.out.println(words);
        System.out.println(breed);
    }
}
class penguin extends birds{
    penguin(){
        breed = "penguin";
    }
    void nonfly(){
        System.out.println(" it cant fly!");
    }
}
class hen extends penguin{
    hen(){
        breed = "hen";
    }
    
}
public class multilevel{
    public static void main(String[] args){
        penguin p = new penguin();
        hen h = new hen();
        p.display();
        p.nonfly();
        h.display();
        p.nonfly();

    }
}
