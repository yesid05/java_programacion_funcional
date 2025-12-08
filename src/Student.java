public class Student {

    private boolean isActive;

    private double score;

    public Student(boolean isActive) {
        this.isActive = isActive;
        score = 4.5;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public boolean isActive() {
        return isActive;
    }

    @Override
    public String toString() {
        return "Student [isActive=" + isActive + ", score=" + score + "]";
    }

    

}
