// Stores marks scored by a student in one subject
public class Marks {
    private Subject subject;
    private int score;

    public Marks(Subject subject, int score) {
        this.subject = subject;
        setScore(score);
    }

    public Subject getSubject() {
        return subject;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
    }

    public int getScore() {
        return score;
    }

    // Marks must be between 0 and 100, otherwise throw an exception
    public void setScore(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100!");
        }
        this.score = score;
    }
}
