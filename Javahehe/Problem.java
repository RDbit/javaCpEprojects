// Identifies the package this class belongs to.
package Javahehe;
// Makes a library class available to this program.
import javax.swing.JOptionPane;
// Makes a library class available to this program.
import java.util.Arrays;

// Declares the program class.
public class Problem {
    // Defines the main method where program execution begins.
    public static void main(String[] args) {

        // Creates an array for storing values used in the calculation.
        int[] numbers = new int[5];

        // Study note: this comment describes nearby program logic.
        // Input 5 numbers
        // Starts a code block for a class, method, condition, loop, or selection.
        for (int i = 0; i < numbers.length; i++) {
            // Opens a dialog to collect text from the user.
            String input = JOptionPane.showInputDialog(
                // Continues the current expression or declaration.
                "Enter number " + (i + 1) + ":"
            // Executes this operation in the current program step.
            );

            // Converts text input into a whole number.
            numbers[i] = Integer.parseInt(input);
        // Closes the current code block.
        }

        // Study note: this comment describes nearby program logic.
        // Sort numbers in ascending order
        // Sorts the array from smallest to largest.
        Arrays.sort(numbers);

        // Study note: this comment describes nearby program logic.
        // Display ascending order
        // Declares text used for input, choices, or output.
        String ascending = "";
        // Starts a code block for a class, method, condition, loop, or selection.
        for (int i = 0; i < numbers.length; i++) {
            // Stores or updates a value used in the program.
            ascending += numbers[i] + " ";
        // Closes the current code block.
        }

        // Study note: this comment describes nearby program logic.
        // Display descending order
        // Declares text used for input, choices, or output.
        String descending = "";
        // Starts a code block for a class, method, condition, loop, or selection.
        for (int i = numbers.length - 1; i >= 0; i--) {
            // Stores or updates a value used in the program.
            descending += numbers[i] + " ";
        // Closes the current code block.
        }

        // Study note: this comment describes nearby program logic.
        // Get largest and smallest
        // Declares a variable that stores a value used by the program.
        int largest = numbers[4];
        // Declares a variable that stores a value used by the program.
        int smallest = numbers[0];

        // Study note: this comment describes nearby program logic.
        // Display results
        // Displays information or a result to the user.
        JOptionPane.showMessageDialog(null,
            // Continues the current expression or declaration.
            "Ascending Order: " + ascending +
            // Continues the current expression or declaration.
            "\nDescending Order: " + descending +
            // Continues the current expression or declaration.
            "\nLargest Number: " + largest +
            // Continues the current expression or declaration.
            "\nSmallest Number: " + smallest,
            // Continues the current expression or declaration.
            "Results",
            // Continues the current expression or declaration.
            JOptionPane.INFORMATION_MESSAGE
        // Executes this operation in the current program step.
        );
    // Closes the current code block.
    }
// Closes the current code block.
}
