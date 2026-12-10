// Q2. Design a class Factorial to calculate the factorial of a given number.
import java.util.Scanner;

class Factorial {
    private int n;

    Factorial(int n) {
        this.n = n;
    }

    long calculate() {
        long fact = 1;
        for (int i = 2; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }
}

public class Assignment2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        if (num < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            Factorial f = new Factorial(num);
            System.out.println("Factorial of " + num + " = " + f.calculate());
        }
        sc.close();
    }
}
