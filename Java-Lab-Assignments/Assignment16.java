// Q16. Interface 'CalculateResult' with calculateTotal(), calculatePercentage(), calculateGrade().
//      Student class implements it.
import java.util.Scanner;

public class Assignment16 {
    interface CalculateResult {
        int calculateTotal();
        double calculatePercentage();
        char calculateGrade();
    }

    static class Student implements CalculateResult {
        String name;
        int[] marks;

        Student(String name, int[] marks) {
            this.name = name;
            this.marks = marks;
        }

        public int calculateTotal() {
            int total = 0;
            for (int m : marks) {
                total += m;
            }
            return total;
        }

        public double calculatePercentage() {
            return (calculateTotal() * 100.0) / (marks.length * 100);
        }

        public char calculateGrade() {
            double p = calculatePercentage();
            if (p >= 75) return 'A';
            else if (p >= 60) return 'B';
            else if (p >= 50) return 'C';
            else if (p >= 40) return 'D';
            else return 'F';
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student name: ");
        String name = sc.nextLine();
        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();
        int[] marks = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter marks (out of 100) for subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }

        Student s = new Student(name, marks);
        System.out.println("\nStudent    : " + s.name);
        System.out.println("Total      : " + s.calculateTotal() + " / " + (n * 100));
        System.out.printf("Percentage : %.2f%%%n", s.calculatePercentage());
        System.out.println("Grade      : " + s.calculateGrade());
        sc.close();
    }
}
