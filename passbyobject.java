class student{
    String name;   
}
public class passbyobject{
    static void changename(student s){
        s.name = "abc";
}
static void main(String[] args) {
    student s1 = new student();
    s1.name = "xyz";
    System.out.println("before :" + s1.name);
    changename(s1);
    System.out.println("after :" + s1.name);
    
}
}

