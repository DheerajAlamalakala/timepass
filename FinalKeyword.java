import java.util.Scanner;
class FinalKeyword {
    final int MAX_VALUE; 
     FinalKeyword(int value)
    {
        MAX_VALUE = value;
    }
    void myMethod()
    {
        System.out.println(MAX_VALUE);
    }

   /* void tryToModifyMaxValue(int newValue)
    {
        try
        {
            MAX_VALUE = newValue;
        } catch (Exception e) 
        {
            System.out.println("Error: Cannot modify a final variable.");
        }
    }*/
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
       // System.out.print("Enter a value for MAX_VALUE: ");
        int value = scanner.nextInt(); 
        FinalKeyword obj = new FinalKeyword(value);
        obj.myMethod();
            // System.out.print("Enter a new value to try to modify MAX_VALUE: ");
        //int newValue = scanner.nextInt();
        //obj.tryToModifyMaxValue(newValue);
       // scanner.close(); 
    }
}
