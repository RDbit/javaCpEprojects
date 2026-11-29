package CPEProblem2; // Set this class package.

import javax.swing.JOptionPane; // Import a library feature.
import java.util.Arrays; // Import a library feature.

public class limanuminput { // Declare the program class.

    public static void main(String[] args) { // Program starts here.

        int[] jayint = new int[5]; // Create an array for stored values.

        for (int i = 0; i < 5; i++) { // Start this code block.

            String input = JOptionPane.showInputDialog( // Ask the user for input.
                null, // Continue the method arguments.
                "Enter number " + (i + 1) + ":", // Continue the method arguments.
                "Input", // Continue the method arguments.
                JOptionPane.QUESTION_MESSAGE // Use a Swing dialog option.
            ); // Perform this program step.

            jayint[i] = Integer.parseInt(input); // Convert text to an integer.
        } // Close this code block.

        Arrays.sort(jayint); // Sort values in ascending order.

        int lowest = jayint[0]; // Store a value for the calculation.
        int highest = jayint[4]; // Store a value for the calculation.

        StringBuilder ascending = new StringBuilder(); // Create text to build the result.

        for (int num : jayint) { // Start this code block.
            ascending.append(num).append(" "); // Perform this program step.
        } // Close this code block.

        StringBuilder descending = new StringBuilder(); // Create text to build the result.

        for (int i = jayint.length - 1; i >= 0; i--) { // Start this code block.
            descending.append(jayint[i]).append(" "); // Perform this program step.
        } // Close this code block.

        String result = // Store text for input or output.
            "Entered Numbers: " + Arrays.toString(jayint) + // Continue this expression.
            "\n\nHighest Number: " + highest + // Continue this expression.
            "\nLowest Number: " + lowest + // Continue this expression.
            "\n\nAscending Order: " + ascending + // Continue this expression.
            "\nDescending Order: " + descending; // Perform this program step.

        JOptionPane.showMessageDialog( // Show information to the user.
            null, // Continue the method arguments.
            result, // Continue the method arguments.
            "Number Results", // Continue the method arguments.
            JOptionPane.INFORMATION_MESSAGE // Use a Swing dialog option.
        ); // Perform this program step.

    } // Close this code block.

} // Close this code block.
