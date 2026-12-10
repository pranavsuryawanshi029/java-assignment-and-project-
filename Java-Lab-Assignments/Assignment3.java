// Q3. Accept an integer and determine whether it is Positive, Negative or Zero.
import java.util.Scanner;

public class Assignment3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int num = sc.nextInt();

        if (num > 0)
            System.out.println(num + " is Positive");
        else if (num < 0)
            System.out.println(num + " is Negative");
        else
            System.out.println("The number is Zero");
        sc.close();
    }
}
