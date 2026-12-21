public class constructor_overload {
    String name;
    int age;
    String dept;
    constructor_overload(){
    name = "sas";
    age = 20;
    }
    constructor_overload(String name){
        this.name = name;
        age = 20;   
    }
    constructor_overload(String n,int a,String d){
        name = n;
        age = a;
        dept = d;
    }
    void display(){
        System.out.println("name:"+name);
        System.out.println("age:"+age);
        System.out.println("dept:"+dept);

    }
    public static void main(String[] args) {
    constructor_overload s1 = new constructor_overload();
    constructor_overload s2 = new constructor_overload("gojo");
    constructor_overload s3 = new constructor_overload("sas",20,"cse");
    s1.display();
    s2.display();
    s3.display();


        
        
    }

}
