public class Student {
    private String name;
    private double[] marks;

    public static final int SUBJECT_COUNT = 5;

    public Student(String name) {
        this.name = name;
        this.marks = new double[SUBJECT_COUNT];
    }

    public String getName() {
        return name;
    }

    public void setMark(int index, double mark) {
        marks[index] = mark;
    }

    public double getMark(int index) {
        return marks[index];
    }

    public double calculateAverage() {
        double sum = 0;
        for (double mark : marks) {
            sum += mark;
        }
        return sum / SUBJECT_COUNT;
    }
}
