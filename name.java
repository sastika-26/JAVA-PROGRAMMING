class name {
    String n = "abc";
    void display(){
        System.out.println("name:"+ n);

    }
    void show(name s){
        s.display();
    }
    void call_display(){
        //passing current object
        show(this);

    }
    
    public static void main(String[] args){
        name n1 = new name();
        n1.call_display();
    } 

    
}

