// Q10. Class with constant pi, radius r, area a. Methods cal_area() and display().
import java.util.Scanner;

class Circle {
    final double pi = 3.14159;
    double r;
    double a;

    Circle(double r) {
        this.r = r;
    }

    void cal_area() {
        a = pi * r * r;
    }

    void display() {
        System.out.println("Radius = " + r);
        System.out.println("Area   = " + a);
    }
}

public class Assignment10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();

        Circle c = new Circle(radius);
        c.cal_area();
        c.display();
        sc.close();
    }
}
