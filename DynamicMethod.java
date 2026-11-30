import java.util.Scanner;
class A {
    int number;
    A(int number) {
        this.number = number;
    }
    void callme() {
        System.out.println("Number in A: " + number);
    }
}
class B extends A {
    B(int number) {
        super(number); 
        this.number = 100 + number;
    }
    void callme() {
        System.out.println("Number in B: " + number);
    }
}
class C extends A {
    C(int number) {
        super(number); 
        this.number = 200 + number;
    }
        void callme() {
        System.out.println("Number in C: " + number);
    }
}
public class DynamicMethod {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
       int num1 = scanner.nextInt();
       int num2 = scanner.nextInt();
        int num3 = scanner.nextInt();
        A a = new A(num1); 
        B b = new B(num2); 
        C c = new C(num3); 
        A r;
         r=a;
        r.callme(); 
        r=b;
        r.callme(); 
       r=c;
        r.callme(); 
        scanner.close();
    }
}
