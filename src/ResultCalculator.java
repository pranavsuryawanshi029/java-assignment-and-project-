// Implements ResultOperations: total, percentage, grade and pass/fail logic
public class ResultCalculator implements ResultOperations {
    private static final int PASS_MARKS = 40;

    // Add marks of all subjects
    public int calculateTotal(Student s) {
        int total = 0;
        for (Marks m : s.getMarksList()) {
            total += m.getScore();
        }
        return total;
    }

    // Each subject is out of 100
    public double calculatePercentage(Student s) {
        int markCount = s.getMarksList().length;
        if (markCount == 0) {
            return 0;
        }
        return calculateTotal(s) * 100.0 / (markCount * 100);
    }

    // Grade based on percentage
    public String calculateGrade(double p) {
        if (p >= 90) return "A+";
        else if (p >= 80) return "A";
        else if (p >= 70) return "B";
        else if (p >= 60) return "C";
        else if (p >= 50) return "D";
        else if (p >= 40) return "E";
        else return "F";
    }

    // Student passes only if every subject is 40 or more
    public boolean isPass(Student s) {
        for (Marks m : s.getMarksList()) {
            if (m.getScore() < PASS_MARKS) {
                return false;
            }
        }
        return true;
    }

    // Calculate everything and store it in the student object
    public void calculate(Student s) {
        s.setTotal(calculateTotal(s));
        s.setPercentage(calculatePercentage(s));
        s.setGrade(calculateGrade(s.getPercentage()));
        s.setResult(isPass(s) ? "Pass" : "Fail");
    }
}
