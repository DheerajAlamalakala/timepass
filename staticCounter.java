import java.util.*;
class Counter2 
{ 
    static Scanner obj=new Scanner(System.in);
    static int count=obj.nextInt();
    Counter2() 
    { 
    count++; 
    } 
} 
class staticCounter 
{ 
    public static void main(String args[]) 
    { 
    Counter2 c1=new Counter2();  
    System.out.println("c1 count="+c1.count); 
    Counter2 c2=new Counter2();  
    System.out.println("c2 count="+c2.count); 
    Counter2 c3=new Counter2();  
    System.out.println("c3 count="+c3.count); 
    Counter2 c4=new Counter2(); 
    System.out.println("c4 count="+c4.count); 
} 
}
