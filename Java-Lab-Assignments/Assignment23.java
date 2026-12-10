// Q23. Accept two numbers and an array index. Perform division and array access,
//      handling ArithmeticException, NumberFormatException and ArrayIndexOutOfBoundsException.
import java.util.Scanner;

public class Assignment23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {10, 20, 30, 40, 50};

        try {
            System.out.print("Enter first number (numerator): ");
            int a = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Enter second number (denominator): ");
            int b = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Enter array index (0 to " + (arr.length - 1) + "): ");
            int index = Integer.parseInt(sc.nextLine().trim());

            int result = a / b;
            System.out.println("Division result = " + result);
            System.out.println("arr[" + index + "] = " + arr[index]);
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException: Please enter valid integers only.");
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: Cannot divide by zero.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException: Index is out of range.");
        } finally {
            System.out.println("Program finished.");
            sc.close();
        }
    }
}
