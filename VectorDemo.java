import java.util.*;
public class VectorDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
            Vector<String> vec = new Vector<>();
        //System.out.print("Enter the number of elements to add: ");
        int numElements = scanner.nextInt();
        scanner.nextLine(); 
        //System.out.print("Enter elements : ");
        for (int i = 0; i < numElements; i++) {     
            String element = scanner.nextLine();
            vec.addElement(element);
        }  
        Enumeration<String> en = vec.elements();
        System.out.println("\nElements are:");
        while (en.hasMoreElements()) {
            System.out.print(en.nextElement() + " ");
        }
        scanner.close();
    }
}
