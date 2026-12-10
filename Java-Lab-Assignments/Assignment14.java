// Q14. Parent class Employee (name, basic salary); child class Manager (bonus).
import java.util.Scanner;

public class Assignment14 {
    static class Employee {
        String name;
        double basicSalary;

        Employee(String name, double basicSalary) {
            this.name = name;
            this.basicSalary = basicSalary;
        }
    }

    static class Manager extends Employee {
        double bonus;

        Manager(String name, double basicSalary, double bonus) {
            super(name, basicSalary);
            this.bonus = bonus;
        }

        double totalSalary() {
            return basicSalary + bonus;
        }

        void display() {
            System.out.println("Manager Name  : " + name);
            System.out.println("Basic Salary  : " + basicSalary);
            System.out.println("Bonus         : " + bonus);
            System.out.println("Total Salary  : " + totalSalary());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter manager name: ");
        String name = sc.nextLine();
        System.out.print("Enter basic salary: ");
        double basic = sc.nextDouble();
        System.out.print("Enter bonus: ");
        double bonus = sc.nextDouble();

        Manager m = new Manager(name, basic, bonus);
        System.out.println();
        m.display();
        sc.close();
    }
}
