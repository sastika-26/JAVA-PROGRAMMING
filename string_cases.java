public class string_cases {
    public static void main(String[] args){
        String a = " python Java Java abc";
        String upper = a.toUpperCase();
        String lower = a.toLowerCase();
        String trimmed = a.trim();
        System.out.println(a);
        System.out.println(upper);
        System.out.println(lower);
        System.out.println(trimmed);
        System.out.println(a.contains("Java"));
        System.out.println(a.indexOf('a'));
        System.out.println(a.lastIndexOf('a'));
        System.out.println(a.startsWith(" Java"));
        System.out.println(a.endsWith("Program "));
        System.out.println(a.replace("Java","python"));
        System.out.println(a.replaceFirst("Java","python"));
        System.out.println(a.replaceAll("Java","python"));
    }
    
}
