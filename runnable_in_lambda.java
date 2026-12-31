
public class runnable_in_lambda {
    public static void main(String[] args ){
        Runnable r = () -> {
            System.out.println("Helo java");
        };
        r.run();
    }
    
}
