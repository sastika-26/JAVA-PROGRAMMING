public class task3 {
    int num ;
    task3(){
        int num ;    
    }
    public void sum(int num){
        if(num%2 == 0){
            System.out.println("even");

        }else{
            System.out.println("odd");
        }

    }
    public static void main(String[] args) {
        task3 t = new task3();

        t.sum(10);

        
    }
    
}
