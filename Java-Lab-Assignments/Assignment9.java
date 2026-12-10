// Q9. Accept elements from user and find the multiplication of all elements in an array.
import java.util.Scanner;

public class Assignment9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        long product = 1;
        for (int value : arr) {
            product *= value;
        }
        System.out.println("Multiplication of all elements = " + product);
        sc.close();
    }
}
