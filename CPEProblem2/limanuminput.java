// Identifies the package this class belongs to.
package CPEProblem2; // Declares the package name

// Makes a library class available to this program.
import javax.swing.JOptionPane; // Imports JOptionPane for popup input and output dialogs
// Makes a library class available to this program.
import java.util.Arrays; // Imports Arrays for sorting and displaying arrays

// Declares the program class.
public class limanuminput { // Declares the class

    // Defines the main method where program execution begins.
    public static void main(String[] args) { // Main method: program execution starts here

        // Creates an array for storing values used in the calculation.
        int[] jayint = new int[5]; // Creates an integer array that can store 5 numbers

        // Study note: this comment describes nearby program logic.
        // Loop that asks the user to enter 5 numbers
        // Starts a code block for a class, method, condition, loop, or selection.
        for (int i = 0; i < 5; i++) {

            // Study note: this comment describes nearby program logic.
            // Displays an input dialog asking the user to enter a number
            // Opens a dialog to collect text from the user.
            String input = JOptionPane.showInputDialog(
                // Continues the current expression or declaration.
                null,
                // Continues the current expression or declaration.
                "Enter number " + (i + 1) + ":", // Displays the current input number
                // Continues the current expression or declaration.
                "Input", // Sets the dialog box title
                // Continues the current expression or declaration.
                JOptionPane.QUESTION_MESSAGE // Sets the dialog message type
            // Executes this operation in the current program step.
            );

            // Converts text input into a whole number.
            jayint[i] = Integer.parseInt(input); // Converts the String input into an integer and stores it in the array
        // Closes the current code block.
        }

        // Sorts the array from smallest to largest.
        Arrays.sort(jayint); // Sorts the array in ascending order (lowest to highest)

        // Declares a variable that stores a value used by the program.
        int lowest = jayint[0]; // Gets the lowest number from the first array position
        // Declares a variable that stores a value used by the program.
        int highest = jayint[4]; // Gets the highest number from the last array position

        // Creates a text builder for assembling output.
        StringBuilder ascending = new StringBuilder(); // Creates an empty StringBuilder for ascending order

        // Study note: this comment describes nearby program logic.
        // Loops through the array from first to last element
        // Starts a code block for a class, method, condition, loop, or selection.
        for (int num : jayint) {
            // Continues the current expression or declaration.
            ascending.append(num).append(" "); // Adds each number followed by a space
        // Closes the current code block.
        }

        // Creates a text builder for assembling output.
        StringBuilder descending = new StringBuilder(); // Creates an empty StringBuilder for descending order

        // Study note: this comment describes nearby program logic.
        // Loops through the array from last element to first element
        // Starts a code block for a class, method, condition, loop, or selection.
        for (int i = jayint.length - 1; i >= 0; i--) {
            // Continues the current expression or declaration.
            descending.append(jayint[i]).append(" "); // Adds each number in reverse order
        // Closes the current code block.
        }

        // Study note: this comment describes nearby program logic.
        // Combines all the results into one String
        // Declares text used for input, choices, or output.
        String result =
            // Continues the current expression or declaration.
            "Entered Numbers: " + Arrays.toString(jayint) + // Converts the array into readable text
            // Continues the current expression or declaration.
            "\n\nHighest Number: " + highest + // Displays the highest number
            // Continues the current expression or declaration.
            "\nLowest Number: " + lowest + // Displays the lowest number
            // Continues the current expression or declaration.
            "\n\nAscending Order: " + ascending + // Displays numbers from lowest to highest
            // Continues the current expression or declaration.
            "\nDescending Order: " + descending; // Displays numbers from highest to lowest

        // Study note: this comment describes nearby program logic.
        // Displays the final results in a message dialog
        // Displays information or a result to the user.
        JOptionPane.showMessageDialog(
            // Continues the current expression or declaration.
            null,
            // Continues the current expression or declaration.
            result, // The result to display
            // Continues the current expression or declaration.
            "Number Results", // Dialog box title
            // Continues the current expression or declaration.
            JOptionPane.INFORMATION_MESSAGE // Sets the dialog message type to information
        // Executes this operation in the current program step.
        );

    // Continues the current expression or declaration.
    } // Ends the main method

// Continues the current expression or declaration.
} // Ends the class
