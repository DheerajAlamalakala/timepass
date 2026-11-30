import java.util.*;
public class StackDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Stack<String> stack = new Stack<>();
        boolean exit = false;
        while (!exit) {
        /*    System.out.println("\nStack Operations Menu:");
            System.out.println("1. Push an element onto the stack");
            System.out.println("2. Pop an element from the stack");
            System.out.println("3. Peek at the top element of the stack");
            System.out.println("4. Check if the stack is empty");
            System.out.println("5. Display all elements in the stack");
            System.out.println("6. Exit"); */
       //     System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); 
            switch (choice) {
                case 1:
                    //System.out.print("Enter the element to push: ");
                    String pushElement = scanner.nextLine();
                    stack.push(pushElement);
             //System.out.println("Element \"" + pushElement + "\" pushed onto the stack.");
                    break;
                case 2:
                    if (stack.isEmpty()) {
                        System.out.println("Stack is empty. Nothing to pop.");
                    } else {
                        String poppedElement = stack.pop();
          //System.out.println("Element \"" + poppedElement + "\" popped from the stack.");
                    }
                    break;
                case 3:
                    if (stack.isEmpty()) {
                        System.out.println("Stack is empty. Nothing to peek.");
                    } else {
                        String topElement = stack.peek();
                    System.out.println("Top element of the stack is \"" + topElement + "\".");
                    }
                    break;
                case 4:
                    if (stack.isEmpty()) {
                        System.out.println("The stack is empty.");
                    } else {
                        System.out.println("The stack is not empty.");
                    }
                    break;
                case 5:
                    if (stack.isEmpty()) {
                        System.out.println("Stack is empty. No elements to display.");
                    } else {
                        System.out.println("Elements in the stack:");
                        for (String element : stack) {
                            System.out.println(element);
                        }
                    }
                    break;
                case 6:
                    exit = true;
                    System.out.println("Exiting program.");
                    break;
                default:
               System.out.println("Invalid choice. Please enter a number between 1 and 6.");
                    break;
            }        }
        scanner.close();
    }
}
