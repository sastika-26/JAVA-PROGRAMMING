
public class LCM {
    public static void main(String[] args) {
        int a = 12;
        int b = 18;
        int max = Math.max(a, b);
        for (int i = max; ; i++) {
            if (i % a == 0 && i % b == 0) {
                System.out.println("LCM = " + i);
                break;
            }
        }
    }
}
