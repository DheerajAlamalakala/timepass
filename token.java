import java.util.*;
import java.util.Scanner;
class token
{ 
    public static void main(String[] args) 
    { 
        String temp; int k,total=0;
        Scanner input=new Scanner(System.in);
        //System.out.println("Enter the Numbers : "); 
        String sentence=input.nextLine(); 
     
        StringTokenizer s1=new StringTokenizer(sentence);
        System.out.println("Total Number of tokens:"+s1.countTokens()); 
        while(s1.hasMoreTokens()) 
        { 
            temp=s1.nextToken();   
            try{
            k=Integer.parseInt(temp);
            System.out.print(k+" ");
            total=total+k;
            }
            catch(NumberFormatException e)
            {
                System.out.println();
                System.out.println("non integer is encountered. terminated.");
                return;
            }
    
        } 
        System.out.println();
        System.out.println("Sum of tokens :"+total); 
    } 
} 
