public class split_string {
    public static void main(String[] args) {
        String a = "ababababab";
        System.out.println(a);
        String[] arr = a.split("a");
        for(int i = 0;i<arr.length;i++){
           System.out.println(arr[i]);
    }
    
}
}
