import java.util.function.Function;
public class lambda_function {
    public static void main(String[] args){
        Function<Integer,Integer> calculate = number -> {
            int square = number*number;
            return square;
        };
        int result = calculate.apply(5);
        System.out.println("Square: "+result);
    }
    
}
