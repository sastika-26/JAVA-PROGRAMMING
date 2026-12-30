import java.util.*;
public class hashset {
    public static void main(String[] args){
        HashSet<String> course = new HashSet<>();
        course.add("java");
        course.add("c++");
        course.add("java");
        course.add("python");
        System.out.println(course);
        Iterator<String> itr = course.iterator();
        while(itr.hasNext()){
            String n = itr.next();
            if(n.equals("python")){
                itr.remove();
            }
        }
        System.out.println(course);
        System.out.println(course.size());

    }
    
}
