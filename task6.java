class employee{
    void bonus(double salary){
        double s = salary;
        System.out.println("salary: "+s);
    }
}
class manager extends employee{
    @Override
    void bonus(double salary){
        double b = salary*15/100;
        double bm = salary+b;
        System.out.println("new salary: "+bm);
    }
}
public class task6{
    public static void main(String[] args){
        employee e = new employee();
        manager m = new manager();
        m.bonus(5000);
        m.bonus(5000);

        
    } 
}