class box<T>{
    T value;
    box(T value){
        this.value = value;
    }
    void display(){
        System.out.println("value: "+ value);

    }
}


public class generic_class {
    public static void main(String[] args) {
        box<Integer> obj1 = new box<>(100);
        box<String> obj2 = new box<>("gojo");
        box<Double> obj3 = new box<>(9.00);
        obj1.display();
        obj2.display();
        obj3.display();

        
    }
    
}
