
/*
 * Purpose: Runs the Student Result Management System.
 * Author: Rehmat Gulzar
 * Date: 01-12-2026
 */

/**
 * Main class that displays student results.
 */
public class Main {

    /**
     * Starts the program and displays student information.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {

        Student student = new Student("Rehmat", 101, 85);

        ResultCalculator calculator = new ResultCalculator();

        String grade = calculator.calculateGrade(student.getMarks());

        System.out.println("Student Result");
        System.out.println("--------------------");
        System.out.println("Name: " + student.getName());
        System.out.println("Roll Number: " + student.getRollNumber());
        System.out.println("Marks: " + student.getMarks());
        System.out.println("Grade: " + grade);
    }
}
