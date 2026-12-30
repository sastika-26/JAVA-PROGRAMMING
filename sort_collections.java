import java.util.*;
public class sort_collections 
{public static void main(String[] args) {
    ArrayList<String> name = new ArrayList<>();
    name.add("varma");
    name.add("kiran");
    name.add("zayn");
    name.add("tara");
    Collections.sort(name);
    System.out.println("ASCENDING : "+name);
    Collections.sort(name,Collections.reverseOrder());
    System.out.println("DESCENDING : "+name);
    
}
    
}
