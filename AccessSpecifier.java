import java.util.Scanner;
interface Exam {
    void percent_cal();
}
class Student {
    String name;
    int roll_no, mark1, mark2;
    Student(String n, int r, int m1, int m2) {
        name = n;
        roll_no = r;
        mark1 = m1;
        mark2 = m2;
    }
    void display() {
        System.out.println("Name of Student: " + name);
        System.out.println("Roll No. of Student: " + roll_no);
        System.out.println("Marks of Subject 1: " + mark1);
        System.out.println("Marks of Subject 2: " + mark2);

    }
}
class Result extends Student implements Exam {
    Result(String n, int r, int m1, int m2) {
        super(n, r, m1, m2);
    }
    public void percent_cal() {
        int total = (mark1 + mark2);
        float percent = total * 100.0f / 200;
        System.out.println("Percentage: " + percent + "%");
    }
    void display() {
        super.display();
    }
}

class MultipleInheritance {
    public static void main(String args[]) {
        Scanner obj = new Scanner(System.in);
        String sname = obj.nextLine();
        int rollno = obj.nextInt();
        int m1 = obj.nextInt();
        int m2 = obj.nextInt();
        Result R = new Result(sname, rollno, m1, m2);
        R.display();
        R.percent_cal();
        obj.close();
    }}
4D)
import java.util.Scanner;
class A {
    private int a;
    public int b;
    protected int c;
    int d;
    void setA(int a) {
        this.a = a;
    }
    void print() {
        System.out.println(a + " " + b + " " + c + " " + d);
    }
}
class B {
    A x = new A();
    void print1() {
        x.print();
     //   x.c=10; // This line will throw an error trying to access private variable
    }
}
class AccessSpecifier {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       A objA = new A();
        int a = sc.nextInt();
        objA.setA(a);
       objA.b = sc.nextInt();
        objA.c = sc.nextInt();
        objA.d = sc.nextInt();
        B y = new B();
        y.x = objA;  // Assign the user-input object to B's object
        y.print1();
       sc.close();
         }
    }
