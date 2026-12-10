
import java.util.Scanner;

// Menu-driven main class
public class Main {

    static Scanner sc = new Scanner(System.in);
    static ResultManager manager = new ResultManager();
    static boolean subjectsAdded = false;

    // Read valid integer input
    static int readInt(String msg) {
        while (true) {
            System.out.print(msg);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    // Add student
    static void addStudent() {

        // Set up subjects when adding the first student
        if (!subjectsAdded) {
            int n = 0;

            while (n < 1) {
                n = readInt("Enter number of subjects: ");
                if (n < 1) {
                    System.out.println("Enter at least one subject!");
                }
            }

            for (int i = 1; i <= n; i++) {
                System.out.print("Enter subject " + i + ": ");
                manager.addSubject(sc.nextLine().trim());
            }

            subjectsAdded = true;
        }

        int roll = readInt("Enter Roll Number: ");

        if (manager.findByRoll(roll) != null) {
            System.out.println("Roll number already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        Student s;

        try {
            s = new Student(roll, name);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return;
        }

        for (Subject sub : manager.getSubjects()) {
            while (true) {
                int score = readInt("Marks in " + sub.getName() + " (0-100): ");

                try {
                    s.addMarks(new Marks(sub, score));
                    break;
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            }
        }

        manager.addStudent(s);
        System.out.println("Student added successfully!");
    }

    // Main method
    public static void main(String[] args) {

        int choice = 0;

        while (choice != 10) {

            System.out.println("\n========== STUDENT RESULT MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student by Roll Number");
            System.out.println("4. Search Student by Name");
            System.out.println("5. Calculate Student Result");
            System.out.println("6. Display Class Topper");
            System.out.println("7. Display Subject-wise Average");
            System.out.println("8. Display Failed Students");
            System.out.println("9. Display Student Ranking");
            System.out.println("10. Exit");
            System.out.println("======================================================");

            choice = readInt("Enter your choice: ");

            switch (choice) {
                //add students
                case 1:
                    addStudent();
                    break;
                //
                case 2:
                    manager.showAll();
                    break;

                case 3:
                    Student s = manager.findByRoll(
                        readInt("Enter Roll Number: ")
                    );

                    if (s == null)
                        System.out.println("Student not found!");
                    else
                        manager.showDetails(s);
                    break;

                case 4:
                    System.out.print("Enter Name: ");

                    Student[] found =
                        manager.findByName(sc.nextLine());

                    if (found.length == 0)
                        System.out.println("Student not found!");

                    for (Student st : found) {
                        manager.showDetails(st);
                    }
                    break;

                case 5:
                    Student r = manager.findByRoll(
                        readInt("Enter Roll Number: ")
                    );

                    if (r == null)
                        System.out.println("Student not found!");
                    else
                        manager.calculateResult(r);
                    break;

                case 6:
                    manager.showTopper();
                    break;

                case 7:
                    manager.showSubjectAverage();
                    break;

                case 8:
                    manager.showFailed();
                    break;

                case 9:
                    manager.showRanking();
                    break;

                case 10:
                    System.out.println("Thank you for using Student Result Management System!");
                    break;

                default:
                    System.out.println("Invalid choice! Enter 1 to 10.");
            }
        }

        sc.close();
    }
}
