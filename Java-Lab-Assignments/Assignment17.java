// Q17. Accept runs scored in one over of a cricket match.
//      0 = no run, -1 = No Ball (counts 1 extra run and throws NoBallException).
import java.util.Scanner;

class NoBallException extends Exception {
    NoBallException(String message) {
        super(message);
    }
}

public class Assignment17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalRuns = 0;
        int validBalls = 0;
        int ballNo = 1;

        System.out.println("Enter runs for each ball (0 = no run, -1 = No Ball).");

        while (validBalls < 6) {
            System.out.print("Ball " + ballNo + ": ");
            int runs = sc.nextInt();
            ballNo++;

            try {
                if (runs == -1) {
                    throw new NoBallException("No Ball! One extra run added. Bowl again.");
                }
                totalRuns += runs;
                validBalls++;
            } catch (NoBallException e) {
                System.out.println(e.getMessage());
                totalRuns += 1; // extra run for the no ball
            }
        }

        System.out.println("\nTotal runs scored in the over = " + totalRuns);
        sc.close();
    }
}
