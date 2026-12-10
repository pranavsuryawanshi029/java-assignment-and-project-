// Q21. Student records using ArrayList: add, search, update, delete and display.
import java.util.ArrayList;
import java.util.Scanner;

public class Assignment21 {
    static class Student {
        int rollNo;
        String name;
        double marks;

        Student(int rollNo, String name, double marks) {
            this.rollNo = rollNo;
            this.name = name;
            this.marks = marks;
        }

        void display() {
            System.out.println("Roll No: " + rollNo + " | Name: " + name + " | Marks: " + marks);
        }
    }

    static ArrayList<Student> list = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static Student find(int roll) {
        for (Student s : list) {
            if (s.rollNo == roll) return s;
        }
        return null;
    }

    static void addStudent() {
        System.out.print("Enter roll number: ");
        int roll = sc.nextInt();
        if (find(roll) != null) {
            System.out.println("A student with this roll number already exists.");
            return;
        }
        sc.nextLine();
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter marks: ");
        double marks = sc.nextDouble();
        list.add(new Student(roll, name, marks));
        System.out.println("Student added.");
    }

    static void searchStudent() {
        System.out.print("Enter roll number to search: ");
        Student s = find(sc.nextInt());
        if (s == null) System.out.println("Student not found.");
        else s.display();
    }

    static void updateStudent() {
        System.out.print("Enter roll number to update: ");
        Student s = find(sc.nextInt());
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        sc.nextLine();
        System.out.print("Enter new name: ");
        s.name = sc.nextLine();
        System.out.print("Enter new marks: ");
        s.marks = sc.nextDouble();
        System.out.println("Student updated.");
    }

    static void deleteStudent() {
        System.out.print("Enter roll number to delete: ");
        Student s = find(sc.nextInt());
        if (s == null) System.out.println("Student not found.");
        else {
            list.remove(s);
            System.out.println("Student deleted.");
        }
    }

    static void displayAll() {
        if (list.isEmpty()) {
            System.out.println("No records available.");
            return;
        }
        for (Student s : list) s.display();
    }

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== STUDENT MANAGEMENT =====");
            System.out.println("1. Add Student");
            System.out.println("2. Search Student");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Display All");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: searchStudent(); break;
                case 3: updateStudent(); break;
                case 4: deleteStudent(); break;
                case 5: displayAll(); break;
                case 6: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 6);
        sc.close();
    }
}
