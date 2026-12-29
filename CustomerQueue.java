import java.util.LinkedList;

public class CustomerQueue { 
    public static void main(String[] args) {

        LinkedList<String> queue = new LinkedList<>();

        queue.add("Arun");
        queue.add("Banu");
        queue.add("Charan");
        queue.add("Divya");

        System.out.println("Initial Queue: " + queue);

        // Add customer at beginning
        queue.addFirst("Kavin");
        System.out.println("After addFirst: " + queue);

        // Add customer at end
        queue.addLast("Priya");
        System.out.println("After addLast: " + queue);

        // Display first and last customers
        System.out.println("First Customer: " + queue.peekFirst());
        System.out.println("Last Customer: " + queue.peekLast());

        // Serve next customer
        if (!queue.isEmpty()) {
            System.out.println("Served Customer: " + queue.poll());
        } else {
            System.out.println("Queue is empty");
        }

        System.out.println("After poll: " + queue);

        // Remove last customer
        if (!queue.isEmpty()) {
            System.out.println("Removed Customer: " + queue.removeLast());
        } else {
            System.out.println("Queue is empty");
        }

        System.out.println("After removeLast: " + queue);

        // Search for a customer
        if (queue.contains("Banu")) {
            System.out.println("Customer is present");
        } else {
            System.out.println("Customer is not present");
        }

        // Check whether queue is empty
        if (queue.isEmpty()) {
            System.out.println("Queue is empty");
        } else {
            System.out.println("Queue is not empty");
        }

        System.out.println("Final Queue: " + queue);
    }
}