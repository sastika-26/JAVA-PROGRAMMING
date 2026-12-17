public class method_overloading {
    static int divide(int a,int b){
        return a/b;
    }
    static double divide(double a,double b){
        return a/b;
    }
    static int divide(int a,int b,int c){
        return (a+b)/c;
    }
    public static void main(String[] args) {
     System.out.println(divide(2,4));
     System.out.println(divide(2.3,5.6));
     System.out.println(divide(2,3,4));   
    }
    
}
