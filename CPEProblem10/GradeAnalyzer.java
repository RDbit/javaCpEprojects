package CPEProblem10; // Places this class in the CPEProblem10 package.

import javax.swing.JOptionPane; // Provides popup dialogs for entering scores and showing results.

public class GradeAnalyzer { // Defines the program that counts exam scores by letter grade.

    public static void main(String[] args) { // Java begins running the program in this method.

        int totalGrades = 0; // Counts valid scores; the negative sentinel is never included.
        int gradeA = 0; // Counts scores from 90 through 100.
        int gradeB = 0; // Counts scores from 80 through 89.
        int gradeC = 0; // Counts scores from 70 through 79.
        int gradeD = 0; // Counts scores from 60 through 69.
        int gradeF = 0; // Counts scores from 0 through 59.

        String input = JOptionPane.showInputDialog( // Prompts for the first score or a negative stop value.
            "Enter exam score (0-100):\nEnter a negative number to stop." // Tells the user the valid range and sentinel rule.
        ); // Finishes opening the input dialog.

        if (input == null) { // Checks whether the user cancelled the dialog.
            return; // Stops the program because there is no score to process.
        } // Ends the cancellation check.

        int score = Integer.parseInt(input); // Converts the entered score text into an integer.

        while (score >= 0) { // Processes scores until a negative sentinel is entered.

            if (score > 100) { // Rejects values above the allowed maximum.

                JOptionPane.showMessageDialog( // Tells the user that this score is invalid.
                    null, // Centers the message dialog on the screen.
                    "Invalid score! Enter a score between 0 and 100." // Explains the permitted score range.
                ); // Finishes showing the invalid-score message.

            } else { // Handles scores from 0 through 100.

                totalGrades++; // Adds this valid score to the total count.

                if (score >= 90) { // Assigns scores 90–100 to grade A.
                    gradeA++; // Adds one to the A count.

                } else if (score >= 80) { // Since A was ruled out, assigns 80–89 to grade B.
                    gradeB++; // Adds one to the B count.

                } else if (score >= 70) { // Assigns the remaining scores 70–79 to grade C.
                    gradeC++; // Adds one to the C count.

                } else if (score >= 60) { // Assigns the remaining scores 60–69 to grade D.
                    gradeD++; // Adds one to the D count.

                } else { // The remaining valid scores are between 0 and 59.
                    gradeF++; // Adds one to the F count.
                } // Ends the letter-grade selection.
            } // Ends processing this valid or invalid score.

            input = JOptionPane.showInputDialog( // Prompts for another score or the negative sentinel.
                "Enter another exam score (0-100):\nEnter a negative number to stop." // Reminds the user how to finish the list.
            ); // Finishes opening the next input dialog.

            if (input == null) { // Checks whether the user cancelled instead of entering another score.
                break; // Stops collecting scores and proceeds to the summary.
            } // Ends the cancellation check.

            score = Integer.parseInt(input); // Converts the next entered score into an integer.
        } // Ends the loop when a negative sentinel is entered or the user cancels.

        String result = "EXAM GRADE SUMMARY\n"; // Starts the text that will contain the final report.

        result += "========================\n"; // Adds a divider under the report heading.

        result += "Total number of grades = " + totalGrades + "\n\n"; // Adds the count of all valid scores.

        result += "Number of A's = " + gradeA + "\n"; // Adds the number of scores graded A.
        result += "Number of B's = " + gradeB + "\n"; // Adds the number of scores graded B.
        result += "Number of C's = " + gradeC + "\n"; // Adds the number of scores graded C.
        result += "Number of D's = " + gradeD + "\n"; // Adds the number of scores graded D.
        result += "Number of F's = " + gradeF + "\n"; // Adds the number of scores graded F.

        result += "========================"; // Adds a closing divider to the report.

        JOptionPane.showMessageDialog( // Displays the completed grade summary.
            null, // Centers the result dialog on the screen.
            result, // Supplies the report text to display.
            "Grade Analyzer", // Sets the title shown on the dialog window.
            JOptionPane.INFORMATION_MESSAGE // Displays the dialog with an information icon.
        ); // Finishes showing the summary dialog.

    } // Ends the main method.

} // Ends the GradeAnalyzer class.
