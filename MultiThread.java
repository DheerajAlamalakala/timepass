class First_Thread implements Runnable
{
    int i=0;
public void run()
{
while(i<5)
{
try
{
System.out.println("Good Morning"); 
i++;
Thread.sleep(1000);
}
catch(InterruptedException e)
{
System.out.println("First Thread is interrupted when sleeping");
}
}
}
}
class Second_Thread implements Runnable
{
 int i=0;
public void run()
{
while(i<5)
{
try
{
System.out.println("Hello");
 i++;
Thread.sleep(2000);
}
catch(InterruptedException e)
{
System.out.println("Second Thread is interrupted when sleeping");
}}
}}
class Third_Thread implements Runnable
{
public void run()
{
    int i=0;
while(i<5)
{
try
{
System.out.println("Welcome"); 
i++;
Thread.sleep(3000);
}
catch(InterruptedException e)
{
System.out.println("Third Thread is interrupted when sleeping");
}
}
}
}
public class MultiThread
{
public static void main(String[] args)
{
First_Thread ft=new First_Thread(); 
Second_Thread st = new Second_Thread(); 
Third_Thread tt=new Third_Thread();
Thread thread1=new Thread(ft); 
thread1.start();
Thread thread2=new Thread(st); 
thread2.start();
Thread thread3=new Thread(tt);
thread3.start();
}
}

