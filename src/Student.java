// Student IS-A Person (inheritance). Stores roll number, marks and result details
public class Student extends Person {
    private int rollNo;
    private Marks[] marksList = new Marks[0];
    private int total;
    private double percentage;
    private String grade;
    private String result;
    private int rank;

    public Student(int rollNo, String name) {
        super(name);
        setRollNo(rollNo);
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        if (rollNo <= 0) {
            throw new IllegalArgumentException("Roll number must be greater than 0!");
        }
        this.rollNo = rollNo;
    }
    

    public Marks[] getMarksList() {
        Marks[] copy = new Marks[marksList.length];
        System.arraycopy(marksList, 0, copy, 0, marksList.length);
        return copy;
    }

    public void addMarks(Marks m) {
        Marks[] expanded = new Marks[marksList.length + 1];
        System.arraycopy(marksList, 0, expanded, 0, marksList.length);
        expanded[marksList.length] = m;
        marksList = expanded;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public double getPercentage() {
        return percentage;
    }

    public void setPercentage(double percentage) {
        this.percentage = percentage;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public int getRank() {
        return rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }
}
