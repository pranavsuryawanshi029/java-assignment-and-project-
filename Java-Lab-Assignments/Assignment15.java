// Q15. Class Distance with feet and inches; getvalue(), showdistance(), convertcenti(), display().
//      Includes a constructor. Two objects are created and shown in centimeters.
import java.util.Scanner;

class Distance {
    int feet;
    int inches;

    Distance() {
        feet = 0;
        inches = 0;
    }

    Distance(int feet, int inches) {
        this.feet = feet;
        this.inches = inches;
    }

    void getvalue() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter feet: ");
        feet = sc.nextInt();
        System.out.print("Enter inches: ");
        inches = sc.nextInt();
    }

    void showdistance() {
        System.out.println("Distance: " + feet + " feet " + inches + " inches");
    }

    double convertcenti() {
        // 1 foot = 30.48 cm, 1 inch = 2.54 cm
        return (feet * 30.48) + (inches * 2.54);
    }

    void display() {
        System.out.printf("Distance in centimeters: %.2f cm%n", convertcenti());
    }
}

public class Assignment15 {
    public static void main(String[] args) {
        Distance d1 = new Distance(5, 7);   // object created using constructor
        Distance d2 = new Distance();       // object whose values are read from the user

        System.out.println("--- Distance 1 ---");
        d1.showdistance();
        d1.display();

        System.out.println("\n--- Distance 2 ---");
        d2.getvalue();
        d2.showdistance();
        d2.display();
    }
}
