// Keeps all students and subjects and handles all result features
public class ResultManager {
    private Student[] students = new Student[0];
    private int studentCount;
    private Subject[] subjects = new Subject[0];
    private int subjectCount;
    private ResultCalculator calculator = new ResultCalculator();

    public Subject[] getSubjects() {
        Subject[] copy = new Subject[subjectCount];
        System.arraycopy(subjects, 0, copy, 0, subjectCount);
        return copy;
    }

    public void addSubject(String name) {
        if (subjectCount == subjects.length) {
            Subject[] expanded = new Subject[Math.max(4, subjects.length * 2)];
            System.arraycopy(subjects, 0, expanded, 0, subjectCount);
            subjects = expanded;
        }
        subjects[subjectCount++] = new Subject(name);
    }

    // Calculate result of the new student, save it and refresh ranks
    public void addStudent(Student s) {
        calculator.calculate(s);
        if (studentCount == students.length) {
            Student[] expanded = new Student[Math.max(4, students.length * 2)];
            System.arraycopy(students, 0, expanded, 0, studentCount);
            students = expanded;
        }
        students[studentCount++] = s;
        updateRanks();
    }

    // Rank = 1 + number of students having higher total (same total = same rank)
    public void updateRanks() {
        for (int i = 0; i < studentCount; i++) {
            Student a = students[i];
            int rank = 1;
            for (int j = 0; j < studentCount; j++) {
                Student b = students[j];
                if (b.getTotal() > a.getTotal()) {
                    rank++;
                }
            }
            a.setRank(rank);
        }
    }

    public Student findByRoll(int rollNo) {
        for (int i = 0; i < studentCount; i++) {
            Student s = students[i];
            if (s.getRollNo() == rollNo) {
                return s;
            }
        }
        return null;
    }

    // Search by name (ignores upper/lower case, partial name allowed)
    public Student[] findByName(String name) {
        int matchCount = 0;
        String query = name.trim().toLowerCase();
        for (int i = 0; i < studentCount; i++) {
            Student s = students[i];
            if (s.getName().toLowerCase().contains(query)) {
                matchCount++;
            }
        }
        Student[] found = new Student[matchCount];
        int foundIndex = 0;
        for (int i = 0; i < studentCount; i++) {
            Student s = students[i];
            if (s.getName().toLowerCase().contains(query)) {
                found[foundIndex++] = s;
            }
        }
        return found;
    }

    // Show full details of one student
    public void showDetails(Student s) {
        System.out.println("\nRoll No    : " + s.getRollNo());
        System.out.println("Name       : " + s.getName());
        for (Marks m : s.getMarksList()) {
            System.out.println(m.getSubject().getName() + " : " + m.getScore());
        }
        System.out.println("Total      : " + s.getTotal());
        System.out.printf("Percentage : %.2f%%\n", s.getPercentage());
        System.out.println("Grade      : " + s.getGrade());
        System.out.println("Result     : " + s.getResult());
        System.out.println("Rank       : " + s.getRank());
    }

    // Show one line per student
    public void showAll() {
        if (studentCount == 0) {
            System.out.println("No students added yet.");
            return;
        }
        System.out.printf("%-6s %-15s %-6s %-8s %-6s %-7s %-4s\n",
                "Roll", "Name", "Total", "Percent", "Grade", "Result", "Rank");
        for (int i = 0; i < studentCount; i++) {
            Student s = students[i];
            System.out.printf("%-6d %-15s %-6d %-8.2f %-6s %-7s %-4d\n", s.getRollNo(), s.getName(),
                    s.getTotal(), s.getPercentage(), s.getGrade(), s.getResult(), s.getRank());
        }
    }

    // Topper = student(s) with the highest total (rank 1)
    public void showTopper() {
        if (studentCount == 0) {
            System.out.println("No students added yet.");
            return;
        }
        System.out.println("CLASS TOPPER");
        for (int i = 0; i < studentCount; i++) {
            Student s = students[i];
            if (s.getRank() == 1) {
                System.out.printf("%s (Roll %d) - Total: %d, Percentage: %.2f%%\n",
                        s.getName(), s.getRollNo(), s.getTotal(), s.getPercentage());
            }
        }
    }

    // Average of each subject = sum of marks / number of students
    public void showSubjectAverage() {
        if (studentCount == 0) {
            System.out.println("No students added yet.");
            return;
        }
        for (int i = 0; i < subjectCount; i++) {
            int sum = 0;
            for (int j = 0; j < studentCount; j++) {
                sum += students[j].getMarksList()[i].getScore();
            }
            System.out.printf("%-15s : %.2f\n", subjects[i].getName(), (double) sum / studentCount);
        }
    }

    // Students whose overall result is Fail (failed in any subject)
    public void showFailed() {
        boolean any = false;
        for (int i = 0; i < studentCount; i++) {
            Student s = students[i];
            if (s.getResult().equals("Fail")) {
                any = true;
                System.out.print(s.getRollNo() + " - " + s.getName() + " (failed in:");
                for (Marks m : s.getMarksList()) {
                    if (m.getScore() < 40) {
                        System.out.print(" " + m.getSubject().getName() + "(" + m.getScore() + ")");
                    }
                }
                System.out.println(" )");
            }
        }
        if (!any) {
            System.out.println("No failed students.");
        }
    }

    // Show students sorted by rank (highest total first)
    public void showRanking() {
        if (studentCount == 0) {
            System.out.println("No students added yet.");
            return;
        }
        Student[] sorted = new Student[studentCount];
        System.arraycopy(students, 0, sorted, 0, studentCount);
        for (int i = 0; i < sorted.length - 1; i++) {
            for (int j = 0; j < sorted.length - 1 - i; j++) {
                if (sorted[j].getTotal() < sorted[j + 1].getTotal()) {
                    Student temp = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = temp;
                }
            }
        }
        System.out.printf("%-5s %-6s %-15s %-6s\n", "Rank", "Roll", "Name", "Total");
        for (Student s : sorted) {
            System.out.printf("%-5d %-6d %-15s %-6d\n", s.getRank(), s.getRollNo(), s.getName(), s.getTotal());
        }
    }

    // Recalculate the result of one student (menu option 5)
    public void calculateResult(Student s) {
        calculator.calculate(s);
        updateRanks();
        showDetails(s);
    }
}
