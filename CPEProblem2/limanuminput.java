package CPEProblem2; // Places this class in the CPEProblem2 package.

import javax.swing.JOptionPane; // Provides popup dialogs for entering numbers and showing results.
import java.util.Arrays; // Provides array sorting and readable array formatting.

public class limanuminput { // Defines the program that reads and sorts five numbers.

    public static void main(String[] args) { // Java starts running the program in this method.

        int[] jayint = new int[5]; // Creates space to store the five integers entered by the user.

        for (int i = 0; i < 5; i++) { // Repeats five times to collect all five numbers.

            String input = JOptionPane.showInputDialog( // Opens a dialog to ask for the current number.
                null, // Centers the input dialog on the screen.
                "Enter number " + (i + 1) + ":", // Shows which number in the sequence the user should enter.
                "Input", // Sets the title of the input dialog.
                JOptionPane.QUESTION_MESSAGE // Displays the dialog with a question icon.
            ); // Stores the user's typed response as text.

            jayint[i] = Integer.parseInt(input); // Converts the response to an integer and stores it at position i.
        } // Ends the loop after all five numbers have been entered.

        Arrays.sort(jayint); // Sorts the array from the smallest number to the largest.

        int lowest = jayint[0]; // Gets the smallest value, now at the first position after sorting.
        int highest = jayint[4]; // Gets the largest value, now at the last position after sorting.

        StringBuilder ascending = new StringBuilder(); // Creates text for the ascending-order list.

        for (int num : jayint) { // Visits each sorted number from first to last.
            ascending.append(num).append(" "); // Adds the current number and a space to the ascending list.
        } // Ends building the ascending-order list.

        StringBuilder descending = new StringBuilder(); // Creates text for the descending-order list.

        for (int i = jayint.length - 1; i >= 0; i--) { // Visits the sorted array from last position to first.
            descending.append(jayint[i]).append(" "); // Adds the current number and a space to the descending list.
        } // Ends building the descending-order list.

        String result = // Starts the text that combines all requested results.
            "Entered Numbers: " + Arrays.toString(jayint) + // Adds the numbers in the array, displayed in sorted order.
            "\n\nHighest Number: " + highest + // Adds the largest entered number on a new line.
            "\nLowest Number: " + lowest + // Adds the smallest entered number on a new line.
            "\n\nAscending Order: " + ascending + // Adds the list from smallest to largest.
            "\nDescending Order: " + descending; // Adds the list from largest to smallest.

        JOptionPane.showMessageDialog( // Opens a dialog to display the completed results.
            null, // Centers the result dialog on the screen.
            result, // Supplies the combined result text to display.
            "Number Results", // Sets the title of the result dialog.
            JOptionPane.INFORMATION_MESSAGE // Displays the dialog with an information icon.
        ); // Finishes showing the results.

    } // Ends the main method.

} // Ends the limanuminput class.
