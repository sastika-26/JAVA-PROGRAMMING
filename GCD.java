public class GCD {
    public static void main(String[] args) {
        int a = 12;
        int b = 18;
        int min = Math.min(a, b);
        for (int i = min; i >= 1; i--) {
            if (a % i == 0 && b % i == 0) {
                System.out.println("GCD = " + i);
                break;
            }
        }
    }
}