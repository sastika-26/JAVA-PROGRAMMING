import java.util.function.Consumer;
public class consumer_in_lambda {
    public static void main(String[] args ){
        Consumer<String> display = name -> {
            System.out.println(name);
            
        };
        display.accept("abc");
    }
    
}
