public class exception_handling2 {
    public static void main(String[] a){
        int total_amount = 5000;
        int qty = 0;
        try{
            System.out.println("program started");
            try {
                int price_per_item = total_amount/qty;
                System.out.println("price per item: " + price_per_item);
                
            } catch (Exception e) {
                System.out.println("quantity cannot be zero");
            }
            System.out.println("order details checked");
            int[] arr = {1,2,3,4,5};
            System.out.println("Order ID: " +arr[8]);
        } catch (Exception e){
            System.out.println("unable to process thge order");
        }
        System.out.println("Application completed..");

    }
    
}
