
/*
 * Purpose: Calculates student grades based on marks.
 * Author: Rehmat Gulzar
 * Date: 01-12-2026
 */

/**
 * Calculates the grade of a student.
 */
public class ResultCalculator {

    /**
     * Calculates the grade using the student's marks.
     *
     * @param marks the student's obtained marks
     * @return the grade according to the marks
     */
    public String calculateGrade(double marks) {

        if (marks >= 80) {
            return "A";
        } else if (marks >= 70) {
            return "B";
        } else if (marks >= 60) {
            return "C";
        } else if (marks >= 50) {
            return "D";
        } else {
            return "Fail";
        }
    }
}

