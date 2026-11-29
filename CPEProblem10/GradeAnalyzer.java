// Identifies the package this class belongs to.
package CPEProblem10; // Declares the package name

// Makes a library class available to this program.
import javax.swing.JOptionPane; // Imports JOptionPane for graphical input and output dialogs

// Declares the program class.
public class GradeAnalyzer { // Declares the GradeAnalyzer class

    // Defines the main method where program execution begins.
    public static void main(String[] args) { // Main method: program execution starts here

        // Study note: this comment describes nearby program logic.
        // Initializes counters for the total number of valid grades and each letter grade
        // Declares a variable that stores a value used by the program.
        int totalGrades = 0;
        // Declares a variable that stores a value used by the program.
        int gradeA = 0;
        // Declares a variable that stores a value used by the program.
        int gradeB = 0;
        // Declares a variable that stores a value used by the program.
        int gradeC = 0;
        // Declares a variable that stores a value used by the program.
        int gradeD = 0;
        // Declares a variable that stores a value used by the program.
        int gradeF = 0;

        // Study note: this comment describes nearby program logic.
        // Displays an input dialog asking the user to enter an exam score
        // Opens a dialog to collect text from the user.
        String input = JOptionPane.showInputDialog(
            // Continues the current expression or declaration.
            "Enter exam score (0-100):\nEnter a negative number to stop."
        // Executes this operation in the current program step.
        );

        // Study note: this comment describes nearby program logic.
        // Checks if the user cancels the input dialog
        // Starts a code block for a class, method, condition, loop, or selection.
        if (input == null) {
            // Ends the current method without a result.
            return; // Terminates the program
        // Closes the current code block.
        }

        // Converts text input into a whole number.
        int score = Integer.parseInt(input); // Converts the String input into an integer

        // Study note: this comment describes nearby program logic.
        // Repeats the loop as long as the entered score is not negative
        // Starts a code block for a class, method, condition, loop, or selection.
        while (score >= 0) {

            // Study note: this comment describes nearby program logic.
            // Checks if the score is greater than 100
            // Starts a code block for a class, method, condition, loop, or selection.
            if (score > 100) {

                // Study note: this comment describes nearby program logic.
                // Displays an error message for an invalid score
                // Displays information or a result to the user.
                JOptionPane.showMessageDialog(
                    // Continues the current expression or declaration.
                    null,
                    // Continues the current expression or declaration.
                    "Invalid score! Enter a score between 0 and 100."
                // Executes this operation in the current program step.
                );

            // Starts a code block for a class, method, condition, loop, or selection.
            } else {

                // Increases a counter or total by one.
                totalGrades++; // Increases the total number of valid grades by 1

                // Study note: this comment describes nearby program logic.
                // Checks if the score belongs to grade A (90-100)
                // Starts a code block for a class, method, condition, loop, or selection.
                if (score >= 90) {
                    // Increases a counter or total by one.
                    gradeA++; // Increases the number of A grades

                // Study note: this comment describes nearby program logic.
                // Checks if the score belongs to grade B (80-89)
                // Starts a code block for a class, method, condition, loop, or selection.
                } else if (score >= 80) {
                    // Increases a counter or total by one.
                    gradeB++; // Increases the number of B grades

                // Study note: this comment describes nearby program logic.
                // Checks if the score belongs to grade C (70-79)
                // Starts a code block for a class, method, condition, loop, or selection.
                } else if (score >= 70) {
                    // Increases a counter or total by one.
                    gradeC++; // Increases the number of C grades

                // Study note: this comment describes nearby program logic.
                // Checks if the score belongs to grade D (60-69)
                // Starts a code block for a class, method, condition, loop, or selection.
                } else if (score >= 60) {
                    // Increases a counter or total by one.
                    gradeD++; // Increases the number of D grades

                // Study note: this comment describes nearby program logic.
                // If the score is below 60, it belongs to grade F
                // Starts a code block for a class, method, condition, loop, or selection.
                } else {
                    // Increases a counter or total by one.
                    gradeF++; // Increases the number of F grades
                // Closes the current code block.
                }
            // Closes the current code block.
            }

            // Study note: this comment describes nearby program logic.
            // Asks the user to enter another exam score
            // Opens a dialog to collect text from the user.
            input = JOptionPane.showInputDialog(
                // Continues the current expression or declaration.
                "Enter another exam score (0-100):\nEnter a negative number to stop."
            // Executes this operation in the current program step.
            );

            // Study note: this comment describes nearby program logic.
            // Checks if the user cancels the input dialog
            // Starts a code block for a class, method, condition, loop, or selection.
            if (input == null) {
                // Exits the current loop or selection branch.
                break; // Exits the while loop
            // Closes the current code block.
            }

            // Converts text input into a whole number.
            score = Integer.parseInt(input); // Converts the next input into an integer
        // Closes the current code block.
        }

        // Study note: this comment describes nearby program logic.
        // Creates a String variable to store the exam grade summary
        // Declares text used for input, choices, or output.
        String result = "EXAM GRADE SUMMARY\n";

        // Study note: this comment describes nearby program logic.
        // Adds a separator line to the result
        // Stores or updates a value used in the program.
        result += "========================\n";

        // Study note: this comment describes nearby program logic.
        // Adds the total number of valid grades to the result
        // Stores or updates a value used in the program.
        result += "Total number of grades = " + totalGrades + "\n\n";

        // Study note: this comment describes nearby program logic.
        // Adds the number of students or scores belonging to each letter grade
        // Stores or updates a value used in the program.
        result += "Number of A's = " + gradeA + "\n";
        // Stores or updates a value used in the program.
        result += "Number of B's = " + gradeB + "\n";
        // Stores or updates a value used in the program.
        result += "Number of C's = " + gradeC + "\n";
        // Stores or updates a value used in the program.
        result += "Number of D's = " + gradeD + "\n";
        // Stores or updates a value used in the program.
        result += "Number of F's = " + gradeF + "\n";

        // Study note: this comment describes nearby program logic.
        // Adds the closing separator line
        // Stores or updates a value used in the program.
        result += "========================";

        // Study note: this comment describes nearby program logic.
        // Displays the final grade summary in a message dialog
        // Displays information or a result to the user.
        JOptionPane.showMessageDialog(
            // Continues the current expression or declaration.
            null,
            // Continues the current expression or declaration.
            result, // Contains the complete grade summary
            // Continues the current expression or declaration.
            "Grade Analyzer", // Sets the dialog box title
            // Continues the current expression or declaration.
            JOptionPane.INFORMATION_MESSAGE // Sets the dialog message type
        // Executes this operation in the current program step.
        );

    // Continues the current expression or declaration.
    } // Ends the main method

// Continues the current expression or declaration.
} // Ends the GradeAnalyzer class
