import java.util.Scanner;
class Demo
{
public void display(char c)
{
System.out.println("Value of character = "+c);
}
public void display(char c, int num)
{
System.out.println("Value of character = "+c);
System.out.println("Value of Integer number = "+num);
}
public void display(int num, double d)
{
System.out.println("Value of Integer number = "+num);
System.out.println("Value of Floating Number = "+d);
}
}
class MethodOverloading
{
public static void main(String args[])
{
Scanner obj = new Scanner(System.in);
char c = obj.next().charAt(0);
int number = obj.nextInt();
double float_number = obj.nextDouble();
Demo ob = new Demo();
ob.display(c);
ob.display(c,number);
ob.display(number,float_number);
}
}
