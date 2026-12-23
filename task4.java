class calculator{
    double calculate_total(double m1,double m2,double m3){
        double m = m1+m2+m3;
        return m;
    }
    double calculate_total(double m ){
        return (m)/3;
    }

}
public class task4{
    public static void main(String[] args) {
        calculator c =  new calculator();
        double a = c.calculate_total(90,90,90);
        double b = c.calculate_total(a);
        System.out.println("total mark:"+ a);
        System.out.println("avarage mark:"+ b);  
    }

}