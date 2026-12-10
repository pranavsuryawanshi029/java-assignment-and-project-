// Q25. Employee File Management System using FileOutputStream and FileInputStream.
//      Employee data (id, name, department, salary) is stored in "employees.dat".
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class Assignment25 {
    static class Employee {
        int id;
        String name;
        String department;
        double salary;

        Employee(int id, String name, String department, double salary) {
            this.id = id;
            this.name = name;
            this.department = department;
            this.salary = salary;
        }

        void display() {
            System.out.println("ID: " + id + " | Name: " + name
                    + " | Department: " + department + " | Salary: " + salary);
        }
    }

    static final String FILE_NAME = "employees.dat";
    static Scanner sc = new Scanner(System.in);

    static void addEmployee() {
        try {
            System.out.print("Enter employee ID: ");
            int id = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Enter name: ");
            String name = sc.nextLine();
            System.out.print("Enter department: ");
            String dept = sc.nextLine();
            System.out.print("Enter salary: ");
            double salary = Double.parseDouble(sc.nextLine().trim());

            Employee emp = new Employee(id, name, dept, salary);

            // 'true' -> append to the existing file
            try (DataOutputStream out = new DataOutputStream(new FileOutputStream(FILE_NAME, true))) {
                out.writeInt(emp.id);
                out.writeUTF(emp.name);
                out.writeUTF(emp.department);
                out.writeDouble(emp.salary);
            }
            System.out.println("Employee saved to file.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number entered: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }

    static void displayEmployees() {
        try (DataInputStream in = new DataInputStream(new FileInputStream(FILE_NAME))) {
            System.out.println("\n--- Employee Records ---");
            while (true) {
                int id = in.readInt();
                String name = in.readUTF();
                String dept = in.readUTF();
                double salary = in.readDouble();
                new Employee(id, name, dept, salary).display();
            }
        } catch (EOFException e) {
            // reached end of file - normal termination of the loop
        } catch (FileNotFoundException e) {
            System.out.println("No records found. Add an employee first.");
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }

    static void searchEmployee() {
        try (DataInputStream in = new DataInputStream(new FileInputStream(FILE_NAME))) {
            System.out.print("Enter employee ID to search: ");
            int searchId = Integer.parseInt(sc.nextLine().trim());
            boolean found = false;
            while (true) {
                int id = in.readInt();
                String name = in.readUTF();
                String dept = in.readUTF();
                double salary = in.readDouble();
                if (id == searchId) {
                    new Employee(id, name, dept, salary).display();
                    found = true;
                    break;
                }
            }
            if (!found) System.out.println("Employee not found.");
        } catch (EOFException e) {
            System.out.println("Employee not found.");
        } catch (FileNotFoundException e) {
            System.out.println("No records found. Add an employee first.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID entered.");
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        int choice = 0;
        do {
            System.out.println("\n===== EMPLOYEE FILE MANAGEMENT =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                choice = 0;
            }

            switch (choice) {
                case 1: addEmployee(); break;
                case 2: displayEmployees(); break;
                case 3: searchEmployee(); break;
                case 4: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 4);
        sc.close();
    }
}
