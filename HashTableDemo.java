import java.util.Hashtable;
import java.util.Enumeration;
import java.util.Scanner;
public class HashTableDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);       
        Hashtable<String, String> hashtable = new Hashtable<>();
        //System.out.print("Enter the number of key-value pairs to add: ");
        int numPairs = scanner.nextInt();
        scanner.nextLine();
        for (int i = 0; i < numPairs; i++) {
            //System.out.print("Enter key " + (i + 1) + ": ");
            String key = scanner.nextLine();
            //System.out.print("Enter value for key \"" + key + "\": ");
            String value = scanner.nextLine();
            hashtable.put(key, value);
        }
        Enumeration<String> keys = hashtable.keys();
        System.out.println("\nHashtable contents:");
        while (keys.hasMoreElements()) {
            String key = keys.nextElement();
            System.out.println("Key: " + key + " Value: " + hashtable.get(key));
        }
        scanner.close();
    }
}

