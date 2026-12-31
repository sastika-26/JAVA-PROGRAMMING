
import java.util.ArrayList;
public class lambda_evenorodd {
    public static void main(String[] args){
        ArrayList<Integer> num = new ArrayList<>();
        num.add(10);
        num.add(66);
        num.add(21);
        num.add(87);
        num.forEach(n ->{
            if(n %2 == 0 ){
                System.out.println(n  + " is even");
            }else{
                System.out.println(n + " is odd");
            }

        });

        
        
        

    }
    
}
