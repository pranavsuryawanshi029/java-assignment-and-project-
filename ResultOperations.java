// Interface: lists the calculations every result calculator must provide
public interface ResultOperations {
    int calculateTotal(Student s);

    double calculatePercentage(Student s);

    String calculateGrade(double percentage);

    boolean isPass(Student s);

    void calculate(Student s);
}
