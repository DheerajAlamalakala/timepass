import java.util.Scanner;
class Bank {
    int getROI() {
        return 0;
    }
}
class SBI extends Bank {
    int getROI() {
        return 8;
    }
}
class ICICI extends Bank {
    int getROI() {
        return 7;
    }
}
class Axis extends Bank {
    int getROI() {
        return 9;
    }
}
class MethodOverriding {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        int c = obj.nextInt();
        if (c >= 1 && c <= 3) {
            switch (c) {
                case 1:
                    SBI s = new SBI();
                    System.out.println("SBI rate of interest=" + s.getROI() + "%");
                    break;
                case 2:
                    ICICI i = new ICICI();
                    System.out.println("ICICI rate of interest=" + i.getROI() + "%");
                    break;
                case 3:
                    Axis a = new Axis();
                    System.out.println("Axis rate of interest=" + a.getROI() + "%");
                    break;
            }
        } else {
            System.out.println("Invalid Input");
        }
    }
}
