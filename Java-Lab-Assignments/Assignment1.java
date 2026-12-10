// Q1. Design a class Sum that accepts a number and calculates the sum of its digits.
import java.util.Scanner;

class Sum {
    private int number;

    Sum(int number) {
        this.number = Math.abs(number);
    }

    int calculate() {
        int n = number, total = 0;
        while (n > 0) {
            total += n % 10;
            n /= 10;
        }
        return total;
    }
}

public class Assignment1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        Sum s = new Sum(num);
        System.out.println("Sum of digits of " + num + " = " + s.calculate());
        sc.close();
    }
}
