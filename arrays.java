public class arrays {
    public static void main(String[] args){
        //declaration
        int[] numbers = new int[5];
        System.out.println(numbers[0]);
        System.out.println(numbers[1]);
        System.out.println(numbers[2]);
        System.out.println(numbers[3]);
        System.out.println(numbers[4]);
        //method 1
        int[] a = {10,20,30,40,50};
        System.out.println("method 1");
        for(int i = 0;i<a.length;i++){
            System.out.println(a[i]);
        }
        //method 2
        int[] b = new int[3];
        b[0] = 100;
        b[1] = 200;
        b[2] = 300;
        System.out.println("method 2");
        for(int i = 0;i<b.length;i++){
            System.out.println(b[i]);
        }


    }
    
}
