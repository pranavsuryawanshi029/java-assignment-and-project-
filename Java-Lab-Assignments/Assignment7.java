// Q7. ATM Menu using Switch Case: a) Balance b) Deposit Money c) Withdraw Money d) Exit
import java.util.Scanner;

public class Assignment7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 5000.0;
        char choice;

        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("a) Balance");
            System.out.println("b) Deposit Money");
            System.out.println("c) Withdraw Money");
            System.out.println("d) Exit");
            System.out.print("Enter your choice: ");
            choice = Character.toLowerCase(sc.next().charAt(0));

            switch (choice) {
                case 'a':
                    System.out.println("Current balance: " + balance);
                    break;
                case 'b':
                    System.out.print("Enter amount to deposit: ");
                    double dep = sc.nextDouble();
                    if (dep > 0) {
                        balance += dep;
                        System.out.println("Deposited " + dep + ". New balance: " + balance);
                    } else {
                        System.out.println("Invalid amount.");
                    }
                    break;
                case 'c':
                    System.out.print("Enter amount to withdraw: ");
                    double wd = sc.nextDouble();
                    if (wd <= 0) {
                        System.out.println("Invalid amount.");
                    } else if (wd > balance) {
                        System.out.println("Insufficient balance.");
                    } else {
                        balance -= wd;
                        System.out.println("Withdrawn " + wd + ". New balance: " + balance);
                    }
                    break;
                case 'd':
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 'd');
        sc.close();
    }
}
