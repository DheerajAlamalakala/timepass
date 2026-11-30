import java.util.Scanner;

class ParamConstructor {
    int Sid;
    String Sname;


    ParamConstructor() {
        Sid = 125;
        Sname = "Sindhu";
    }

    ParamConstructor(int x, String n) {
        Sid = x;
        Sname = n;
    }
    
    void showDetails1() {
        System.out.println("The Default value of the student is:");
        System.out.println("Sid: " + Sid);
        System.out.println("Sname: " + Sname);
    }


    void showDetails2() {
        System.out.println("Sid: " + Sid);
        String[] arr = Sname.split(" ");
             System.out.println("Name of the Student is:");
        if (arr.length==1){
            System.out.println("firstname: " + arr[0]);
        }
        else if (arr.length == 2) {
            System.out.println("firstname: " + arr[0]);
            System.out.println("middlename: " + arr[1]);
        }
        else if (arr.length == 3) {
            System.out.println("firstname: " + arr[0]);
            System.out.println("middlename: " + arr[1]);
            System.out.println("lastname: " + arr[2]);
        }
    }

    public static void main(String[] args)
    {
        ParamConstructor p = new ParamConstructor();
        Scanner obj = new Scanner(System.in);

        int x = obj.nextInt();
          obj.nextLine(); 
        String y = obj.nextLine();

        ParamConstructor p2 = new ParamConstructor(x, y);

        p.showDetails1();
        p2.showDetails2();
        
        obj.close();
    }
}
