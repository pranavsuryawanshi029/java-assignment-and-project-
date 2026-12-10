// Q5. Display the following pattern:
//         1
//       2 1 2
//     3 2 1 2 3
//   4 3 2 1 2 3 4
public class Assignment5 {
    public static void main(String[] args) {
        int rows = 4;
        for (int i = 1; i <= rows; i++) {
            // leading spaces
            for (int s = 1; s <= rows - i; s++) {
                System.out.print("  ");
            }
            // decreasing part: i ... 1
            for (int j = i; j >= 1; j--) {
                System.out.print(j + " ");
            }
            // increasing part: 2 ... i
            for (int j = 2; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
