import java.util.Scanner;
class Parentclass
 {    int num;
}
class superExample extends Parentclass {
    int num1;
    superExample() {
        Scanner scanner = new Scanner(System.in);
        //System.out.print("Enter value for SuperKeyword variable num: ");
        
        super.num=scanner.nextInt();
        this.num1 = scanner.nextInt();
        scanner.close();
       }
    void printNumber() {
        System.out.println("Accessing parentclass variable using super keyword: " + super.num);
        System.out.println("Accessing subclass variable: " + this.num1);
    }
    public static void main(String args[]) {
        superExample obj = new superExample();
        obj.printNumber();
    }
}

