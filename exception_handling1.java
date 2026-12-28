public class exception_handling1 {
    public static void main(String[] args){
        int[] num = {1,2,3};
        int a = 10;
        int b = 0;
        try {
            int c = a/b;
            System.out.println(c);
           
        } catch ( ArithmeticException e) {
            System.out.println("Cannot divide by zero!");
        }

        try {
            System.out.println(num[5]);
            
        } catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Index is out of bound");

        }
        System.out.println("program completed");


}
    
}
