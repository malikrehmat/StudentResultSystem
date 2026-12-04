
public class Student {

    private String name;
    private int rollNumber;
    private double marks;

    /**
     * Creates a student with the given information.
     *
     * @param name the student's name
     * @param rollNumber the student's roll number
     * @param marks the student's obtained marks
     */
    public Student(String name, int rollNumber, double marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    /**
     * Returns the student's name.
     *
     * @return the student's name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the student's roll number.
     *
     * @return the student's roll number
     */
    public int getRollNumber() {
        return rollNumber;
    }

    /**
     * Returns the student's marks.
     *
     * @return the obtained marks
     */
    public double getMarks() {
        return marks;
    }
}
