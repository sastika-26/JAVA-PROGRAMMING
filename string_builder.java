import java.util.Scanner;
public class string_builder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a string:");
        String s = sc.nextLine();
        StringBuilder sb = new StringBuilder(s);
        sb.append("123");
        System.out.println(sb);
        sb.insert(0,"123");
        System.out.println(sb);
        sb.delete(0,3);
        System.out.println(sb);
        sb.deleteCharAt(5);
        System.out.println(sb);
        sb.replace(0,3,"ABC");
        System.out.println(sb);
        sb.reverse();
        System.out.println(sb);
        sb.length();
        System.out.println(sb);
        sb.charAt(4);
        System.out.println(sb);
        System.out.println(sb.capacity());
        sb.setCharAt(3,'a');
        System.out.println(sb);
        sc.close();    
    }
    
}
