package CPEProblem10; // Set this class package.

import javax.swing.JOptionPane; // Import a library feature.

public class GradeAnalyzer { // Declare the program class.

    public static void main(String[] args) { // Program starts here.

        int totalGrades = 0; // Store a value for the calculation.
        int gradeA = 0; // Store a value for the calculation.
        int gradeB = 0; // Store a value for the calculation.
        int gradeC = 0; // Store a value for the calculation.
        int gradeD = 0; // Store a value for the calculation.
        int gradeF = 0; // Store a value for the calculation.

        String input = JOptionPane.showInputDialog( // Ask the user for input.
            "Enter exam score (0-100):\nEnter a negative number to stop." // Continue this expression.
        ); // Perform this program step.

        if (input == null) { // Start this code block.
            return; // Return or end this method.
        } // Close this code block.

        int score = Integer.parseInt(input); // Convert text to an integer.

        while (score >= 0) { // Start this code block.

            if (score > 100) { // Start this code block.

                JOptionPane.showMessageDialog( // Show information to the user.
                    null, // Continue the method arguments.
                    "Invalid score! Enter a score between 0 and 100." // Continue this expression.
                ); // Perform this program step.

            } else { // Start this code block.

                totalGrades++; // Increase the counter by one.

                if (score >= 90) { // Start this code block.
                    gradeA++; // Increase the counter by one.

                } else if (score >= 80) { // Start this code block.
                    gradeB++; // Increase the counter by one.

                } else if (score >= 70) { // Start this code block.
                    gradeC++; // Increase the counter by one.

                } else if (score >= 60) { // Start this code block.
                    gradeD++; // Increase the counter by one.

                } else { // Start this code block.
                    gradeF++; // Increase the counter by one.
                } // Close this code block.
            } // Close this code block.

            input = JOptionPane.showInputDialog( // Ask the user for input.
                "Enter another exam score (0-100):\nEnter a negative number to stop." // Continue this expression.
            ); // Perform this program step.

            if (input == null) { // Start this code block.
                break; // Exit this loop or selection.
            } // Close this code block.

            score = Integer.parseInt(input); // Convert text to an integer.
        } // Close this code block.

        String result = "EXAM GRADE SUMMARY\n"; // Store text for input or output.

        result += "========================\n"; // Add this value to the running total.

        result += "Total number of grades = " + totalGrades + "\n\n"; // Add this value to the running total.

        result += "Number of A's = " + gradeA + "\n"; // Add this value to the running total.
        result += "Number of B's = " + gradeB + "\n"; // Add this value to the running total.
        result += "Number of C's = " + gradeC + "\n"; // Add this value to the running total.
        result += "Number of D's = " + gradeD + "\n"; // Add this value to the running total.
        result += "Number of F's = " + gradeF + "\n"; // Add this value to the running total.

        result += "========================"; // Add this value to the running total.

        JOptionPane.showMessageDialog( // Show information to the user.
            null, // Continue the method arguments.
            result, // Continue the method arguments.
            "Grade Analyzer", // Continue the method arguments.
            JOptionPane.INFORMATION_MESSAGE // Use a Swing dialog option.
        ); // Perform this program step.

    } // Close this code block.

} // Close this code block.
