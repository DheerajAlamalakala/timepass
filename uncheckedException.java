import java.util.Scanner;

public class uncheckedException {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
           // System.out.print("Enter the size of the array: ");
            int size = scanner.nextInt();
            
            int[] arr = new int[size];

           // System.out.println("Enter the elements of the array:");
            for (int i = 0; i < size; i++) {
                arr[i] = scanner.nextInt();
            }

            //System.out.print("Enter the index to access: ");
            int index = scanner.nextInt();
            System.out.println("Element at index " + index + ": " + arr[index]);
            
        } catch (NegativeArraySizeException e) {
            System.out.println("Array size cannot be negative.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("The specified index does not exist");
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
