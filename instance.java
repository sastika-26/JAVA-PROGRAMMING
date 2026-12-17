public class instance{
    String name;
    static void  displayschool(){
        System.out.println("jujutsu higher secondary school");
    }
    void displayname(){
        System.out.print("name:" + name);
    }
    public static void main(String[] args){
        displayschool();
        instance i = new instance();
        i.name = "gojo satoru";
        i.displayname();


    }


    
    
}
