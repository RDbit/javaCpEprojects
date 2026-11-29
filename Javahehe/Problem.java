package Javahehe; // Set this class package.
import javax.swing.JOptionPane; // Import a library feature.
import java.util.Arrays; // Import a library feature.

public class Problem { // Declare the program class.
    public static void main(String[] args) { // Program starts here.

        int[] numbers = new int[5]; // Create an array for stored values.

        for (int i = 0; i < numbers.length; i++) { // Start this code block.
            String input = JOptionPane.showInputDialog( // Ask the user for input.
                "Enter number " + (i + 1) + ":" // Continue this expression.
            ); // Perform this program step.

            numbers[i] = Integer.parseInt(input); // Convert text to an integer.
        } // Close this code block.

        Arrays.sort(numbers); // Sort values in ascending order.

        String ascending = ""; // Store text for input or output.
        for (int i = 0; i < numbers.length; i++) { // Start this code block.
            ascending += numbers[i] + " "; // Add this value to the running total.
        } // Close this code block.

        String descending = ""; // Store text for input or output.
        for (int i = numbers.length - 1; i >= 0; i--) { // Start this code block.
            descending += numbers[i] + " "; // Add this value to the running total.
        } // Close this code block.

        int largest = numbers[4]; // Store a value for the calculation.
        int smallest = numbers[0]; // Store a value for the calculation.

        JOptionPane.showMessageDialog(null, // Show information to the user.
            "Ascending Order: " + ascending + // Continue this expression.
            "\nDescending Order: " + descending + // Continue this expression.
            "\nLargest Number: " + largest + // Continue this expression.
            "\nSmallest Number: " + smallest, // Continue the method arguments.
            "Results", // Continue the method arguments.
            JOptionPane.INFORMATION_MESSAGE // Use a Swing dialog option.
        ); // Perform this program step.
    } // Close this code block.
} // Close this code block.
