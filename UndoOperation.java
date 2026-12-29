import java.util.Vector;
import java.util.Stack;
import java.util.Scanner;

public class UndoOperation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Vector<String> actions = new Vector<>();
        Stack<String> stack = new Stack<>();

        // Collect actions from user
        for (int i = 1; i <= 4; i++) {
            System.out.print("Enter action " + i + ": ");
            String action = sc.nextLine();
            actions.add(action);
        }

        // Display all recorded actions
        System.out.println("Recorded Actions: " + actions);

        // Push actions into stack
        for (String action : actions) {
            stack.push(action);
        }

        // Display most recent action
        if (!stack.empty()) {
            System.out.println("Recent Action: " + stack.peek());
        }

        // Undo operation
        if (!stack.empty()) {
            System.out.println("Undo Action: " + stack.pop());
        } else {
            System.out.println("Stack is empty. Cannot undo.");
        }

        System.out.println("After Undo: " + stack);

        // Add a new action
        System.out.print("Enter new action: ");
        String newAction = sc.nextLine();

        stack.push(newAction);

        // Search for an action
        System.out.print("Enter action to search: ");
        String search = sc.nextLine();

        int position = stack.search(search);

        if (position == -1) {
            System.out.println("Action not found");
        } else {
            System.out.println("Action found at position: " + position);
        }

        // Check whether stack is empty
        if (stack.empty()) {
            System.out.println("Stack is empty");
        } else {
            System.out.println("Stack is not empty");
        }

        System.out.println("Final Stack: " + stack);
        System.out.println("Original Vector: " + actions);

        sc.close();
    }
}