import java.util.*;
public class iterator_in_java {
    public static void main(String[] args) {
        ArrayList<String> name = new ArrayList<>();
        
        name.add("sam");
        name.add("ram");
        name.add("karan");
        name.add("madhan");
        Iterator<String> itr = name.iterator();
        while(itr.hasNext()){
            String n = itr.next();
            if(n.equals("madhan")){
                itr.remove();
            }
        }
        System.out.println("Updated student list:"+name);

        
    }
    
}
