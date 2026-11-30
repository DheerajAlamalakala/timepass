import java.util.ArrayList;
import java.util.Scanner;
public class ArrayListDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Create the ArrayList
        ArrayList<Integer> arrayList = new ArrayList<>();
        while (true) {
           /* System.out.println("\nMenu:");
            System.out.println("1. Add elements to the ArrayList");
            System.out.println("2. Add elements at a specific index using set()");
            System.out.println("3. Remove elements by index");
            System.out.println("4. Display the ArrayList");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: "); */
            int choice = scanner.nextInt();
           switch (choice) {
                case 1:
                    // Add elements to the ArrayList
                   // System.out.print("How many elements do you want to add? ");
                    int numElements = scanner.nextInt();
                    for (int i = 0; i < numElements; i++) {
                        //System.out.print("Enter element to add: ");
                        int element = scanner.nextInt();
                        arrayList.add(element);
                    }
                    break;
               case 2:
                    // Add elements at a specific index using set()
                    if (arrayList.isEmpty()) {
                        System.out.println("The list is empty. Please add elements first.");
                    } else {
                      //  System.out.print("Enter the element to add: ");
                        int element_set = scanner.nextInt();
                     //   System.out.print("Enter the index to add the element at: ");
                        int index_set = scanner.nextInt();
                        if (index_set >= 0 && index_set < arrayList.size()) {
                            arrayList.set(index_set, element_set);
                        } else {
                      System.out.println("Index out of bounds. Please enter a valid index.");
                        }
                    }
                    break;
                case 3:
                    // Remove elements by index
                    if (arrayList.isEmpty()) {
                        System.out.println("The list is empty. Please add elements first.");
                    } else {
                       // System.out.print("Enter the index of the element to remove: ");
                        int index_remove = scanner.nextInt();
                        if (index_remove >= 0 && index_remove < arrayList.size()) {
                            arrayList.remove(index_remove);
                            System.out.println("Element removed.");
                        } else {
                      System.out.println("Index out of bounds. Please enter a valid index.");
                        }
                    }
                    break;
                case 4:
                    // Display the ArrayList
                    if (arrayList.isEmpty()) {
                        System.out.println("The list is empty. Please add elements first.");
                    } else {
                        System.out.println("Current ArrayList: " + arrayList);
                    }
                    break;
                case 5:
                    // Exit the program
                    System.out.println("Exiting...");
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }
}


