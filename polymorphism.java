//type:compile time
public class polymorphism {
    void day(int a,int b){
        System.out.println("days in numbers:" + a +"&" + b);
    }
    void day(String a,String b){
        System.out.println("days in words:"+ a+"&"+b);
    }
    void day(int a,int b,int c){
        System.out.println("the days are:"+a+" "+b+" "+c);
    }
    public static void main(String[] args) {
        polymorphism p = new polymorphism();
        p.day(1,2);
        p.day("monday","sunday");
        p.day(1,2,3);
        
    }
    
}
