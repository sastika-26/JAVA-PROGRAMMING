
import java.util.*;

public class list_iterator {
    public static void main(String[] args) {
        ArrayList<String> subject = new ArrayList<>();

        
        
        subject.add("java");
        subject.add("C++");
        subject.add("python");
        subject.add("R");
        subject.add("C");
        ListIterator<String> itr = subject.listIterator();
        System.out.println("In forward: ");
        while(itr.hasNext()){
            String n = itr.next();
            System.out.println(n);
            
            }
            
        System.out.println("In backward: ");
        while(itr.hasPrevious()){
            String p = itr.previous();
            System.out.println(p);
        }
        
        
        

        
    }
    
}
