import java.util.*;
class this_keyword 
{ 

int class_var;
public static void main(String args[]) 
{ 
this_keyword  obj = new this_keyword (); 
Scanner s=new Scanner(System.in);
int x=s.nextInt();
obj.class_var=s.nextInt();
System.out.println("Value of Instance variable in main  :" +obj.class_var);
System.out.println("Value of Local variable in main  :" + x);
obj.method(x); 
obj.method(); 
}

void method(int y) 
{ 
y=90;  // Local Variable
class_var = 100; 
System.out.println("Value of Instance variable  :" + this.class_var);  
System.out.println("Value of Local variable  :" + y); 
} 
void method() 
{ 
int z = 40; // Local Variable
System.out.println("Value of Instance variable :" + this.class_var); 
System.out.println("Value of Local variable z:" + z); 
}} 

