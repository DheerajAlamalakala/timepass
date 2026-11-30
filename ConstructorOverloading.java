import java.util.Scanner; 
class ConstructorOverloading {
    int i, j;

    
    public ConstructorOverloading() {
        i = 100;
        j = 200;
        System.out.println("Inside default constructor");
        System.out.println("Value of i: " + i + " and j: " + j);
    }

    public ConstructorOverloading(int q) {
        System.out.println("Inside single parameter constructor with int value = " + q);
    }

    public ConstructorOverloading(String str) {
        System.out.println("Inside single parameter constructor with String object");
        System.out.println("String Value = " + str);
    }

    public ConstructorOverloading(int p, double k) {
        System.out.println("Inside double parameter constructor value of p = " + p + " and k = " + k);
    }


    public static void main(String args[]) {
        Scanner ob = new Scanner(System.in);
        int x = ob.nextInt();
        ob.nextLine();
        String str = ob.nextLine();
        double y = ob.nextDouble();
        ConstructorOverloading ob1 = new ConstructorOverloading();         
        ConstructorOverloading ob2 = new ConstructorOverloading(x);     
        ConstructorOverloading ob3 = new ConstructorOverloading(str); 
        ConstructorOverloading ob4 = new ConstructorOverloading(x, y); 
    }
}


