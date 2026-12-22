class employee {
    private String company = "Abc company";
    String name ;
    int deptid;
    void display(){
        System.out.println("company:"+company);
        System.out.println("name:"+name);
        System.out.println("deptid:"+deptid);
    }
    
}
class manager extends employee{
    manager(){
    name = "gojo";
    deptid = 123;
    }

}
class developer extends employee{
    developer(){
    name = "yuji";
    deptid = 456;
    }

}
public class employee_detailss{
    public static void main(String[] args){
        manager m = new manager();
        developer d = new developer();
        m.display();
        d.display();
    }


}
