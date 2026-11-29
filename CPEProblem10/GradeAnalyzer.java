package CPEProblem10; // Declares the package name

import javax.swing.JOptionPane; // Imports JOptionPane for graphical input and output dialogs

public class GradeAnalyzer { // Declares the GradeAnalyzer class

    public static void main(String[] args) { // Main method: program execution starts here

        // Initializes counters for the total number of valid grades and each letter grade
        int totalGrades = 0;
        int gradeA = 0;
        int gradeB = 0;
        int gradeC = 0;
        int gradeD = 0;
        int gradeF = 0;

        // Displays an input dialog asking the user to enter an exam score
        String input = JOptionPane.showInputDialog(
            "Enter exam score (0-100):\nEnter a negative number to stop."
        );

        // Checks if the user cancels the input dialog
        if (input == null) {
            return; // Terminates the program
        }

        int score = Integer.parseInt(input); // Converts the String input into an integer

        // Repeats the loop as long as the entered score is not negative
        while (score >= 0) {

            // Checks if the score is greater than 100
            if (score > 100) {

                // Displays an error message for an invalid score
                JOptionPane.showMessageDialog(
                    null,
                    "Invalid score! Enter a score between 0 and 100."
                );

            } else {

                totalGrades++; // Increases the total number of valid grades by 1

                // Checks if the score belongs to grade A (90-100)
                if (score >= 90) {
                    gradeA++; // Increases the number of A grades

                // Checks if the score belongs to grade B (80-89)
                } else if (score >= 80) {
                    gradeB++; // Increases the number of B grades

                // Checks if the score belongs to grade C (70-79)
                } else if (score >= 70) {
                    gradeC++; // Increases the number of C grades

                // Checks if the score belongs to grade D (60-69)
                } else if (score >= 60) {
                    gradeD++; // Increases the number of D grades

                // If the score is below 60, it belongs to grade F
                } else {
                    gradeF++; // Increases the number of F grades
                }
            }

            // Asks the user to enter another exam score
            input = JOptionPane.showInputDialog(
                "Enter another exam score (0-100):\nEnter a negative number to stop."
            );

            // Checks if the user cancels the input dialog
            if (input == null) {
                break; // Exits the while loop
            }

            score = Integer.parseInt(input); // Converts the next input into an integer
        }

        // Creates a String variable to store the exam grade summary
        String result = "EXAM GRADE SUMMARY\n";

        // Adds a separator line to the result
        result += "========================\n";

        // Adds the total number of valid grades to the result
        result += "Total number of grades = " + totalGrades + "\n\n";

        // Adds the number of students or scores belonging to each letter grade
        result += "Number of A's = " + gradeA + "\n";
        result += "Number of B's = " + gradeB + "\n";
        result += "Number of C's = " + gradeC + "\n";
        result += "Number of D's = " + gradeD + "\n";
        result += "Number of F's = " + gradeF + "\n";

        // Adds the closing separator line
        result += "========================";

        // Displays the final grade summary in a message dialog
        JOptionPane.showMessageDialog(
            null,
            result, // Contains the complete grade summary
            "Grade Analyzer", // Sets the dialog box title
            JOptionPane.INFORMATION_MESSAGE // Sets the dialog message type
        );

    } // Ends the main method

} // Ends the GradeAnalyzer class