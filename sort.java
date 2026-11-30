import java.util.Scanner;
public class sort
{
    public static void main(String[] args) 
    {
        int n;
        String temp;
        Scanner s = new Scanner(System.in);
       // System.out.print("Enter number of names you want to enter:");
        n = s.nextInt();
        s.nextLine();
        String names[] = new String[n];
       
        for(int i = 0; i < n; i++)
        {
            names[i] = s.nextLine();
           
        }
        
        for (int i = 0; i < n; i++) 
        {
            for (int j = i + 1; j < n; j++) 
            {
                if (names[i].compareTo(names[j])>0) 
                {
                    temp = names[i];
                    names[i] = names[j];
                    names[j] = temp;
                }
            }
        }
        System.out.print("Names in Sorted Order:");
        for (int i = 0; i < n - 1; i++) 
        {
            System.out.print(names[i] + ",");
        }
        System.out.print(names[n - 1]);
    }
}
