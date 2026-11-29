package CPEProblem2; // Declares the package name

import javax.swing.JOptionPane; // Imports JOptionPane for popup input and output dialogs
import java.util.Arrays; // Imports Arrays for sorting and displaying arrays

public class limanuminput { // Declares the class

    public static void main(String[] args) { // Main method: program execution starts here

        int[] jayint = new int[5]; // Creates an integer array that can store 5 numbers

        // Loop that asks the user to enter 5 numbers
        for (int i = 0; i < 5; i++) {

            // Displays an input dialog asking the user to enter a number
            String input = JOptionPane.showInputDialog(
                null,
                "Enter number " + (i + 1) + ":", // Displays the current input number
                "Input", // Sets the dialog box title
                JOptionPane.QUESTION_MESSAGE // Sets the dialog message type
            );

            jayint[i] = Integer.parseInt(input); // Converts the String input into an integer and stores it in the array
        }

        Arrays.sort(jayint); // Sorts the array in ascending order (lowest to highest)

        int lowest = jayint[0]; // Gets the lowest number from the first array position
        int highest = jayint[4]; // Gets the highest number from the last array position

        StringBuilder ascending = new StringBuilder(); // Creates an empty StringBuilder for ascending order

        // Loops through the array from first to last element
        for (int num : jayint) {
            ascending.append(num).append(" "); // Adds each number followed by a space
        }

        StringBuilder descending = new StringBuilder(); // Creates an empty StringBuilder for descending order

        // Loops through the array from last element to first element
        for (int i = jayint.length - 1; i >= 0; i--) {
            descending.append(jayint[i]).append(" "); // Adds each number in reverse order
        }

        // Combines all the results into one String
        String result =
            "Entered Numbers: " + Arrays.toString(jayint) + // Converts the array into readable text
            "\n\nHighest Number: " + highest + // Displays the highest number
            "\nLowest Number: " + lowest + // Displays the lowest number
            "\n\nAscending Order: " + ascending + // Displays numbers from lowest to highest
            "\nDescending Order: " + descending; // Displays numbers from highest to lowest

        // Displays the final results in a message dialog
        JOptionPane.showMessageDialog(
            null,
            result, // The result to display
            "Number Results", // Dialog box title
            JOptionPane.INFORMATION_MESSAGE // Sets the dialog message type to information
        );

    } // Ends the main method

} // Ends the class