// Q24. Login application with custom exception InvalidLoginException (throw and throws).
import java.util.Scanner;

class InvalidLoginException extends Exception {
    InvalidLoginException(String message) {
        super(message);
    }
}

public class Assignment24 {
    static final String USERNAME = "admin";
    static final String PASSWORD = "admin123";

    static void login(String user, String pass) throws InvalidLoginException {
        if (!USERNAME.equals(user)) {
            throw new InvalidLoginException("Invalid username.");
        }
        if (!PASSWORD.equals(pass)) {
            throw new InvalidLoginException("Invalid password.");
        }
        System.out.println("Login successful! Welcome, " + user + ".");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int attempts = 3;
        boolean success = false;

        while (attempts > 0 && !success) {
            System.out.print("Enter username: ");
            String user = sc.nextLine();
            System.out.print("Enter password: ");
            String pass = sc.nextLine();

            try {
                login(user, pass);
                success = true;
            } catch (InvalidLoginException e) {
                attempts--;
                System.out.println("Login failed: " + e.getMessage()
                        + " Attempts left: " + attempts);
            }
        }

        if (!success) {
            System.out.println("Too many failed attempts. Account locked.");
        }
        sc.close();
    }
}
