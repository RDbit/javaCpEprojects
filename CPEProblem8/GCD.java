package CPEProblem8; // Places this class in the CPEProblem8 package.

import javax.swing.*; // Imports Swing components and dialog tools for the interface.
import java.awt.GridLayout; // Imports the layout used to arrange the input controls.

public class GCD { // Defines the program that finds the greatest common divisor.
    public static void main(String[] args) { // Java begins running the program in this method.

        JTextField num1Field = new JTextField(); // Creates a box for entering the first integer.
        JTextField num2Field = new JTextField(); // Creates a box for entering the second integer.

        JPanel panel = new JPanel(new GridLayout(2, 2, 5, 5)); // Arranges two labels and two input boxes in a grid.

        panel.add(new JLabel("Enter first integer:")); // Labels the first input box.
        panel.add(num1Field); // Adds the first input box to the panel.

        panel.add(new JLabel("Enter second integer:")); // Labels the second input box.
        panel.add(num2Field); // Adds the second input box to the panel.

        int result = JOptionPane.showConfirmDialog( // Opens the input panel with OK and Cancel buttons.
            null, // Centers the dialog on the screen.
            panel, // Displays the panel containing both integer inputs.
            "GCD Calculator", // Sets the dialog window title.
            JOptionPane.OK_CANCEL_OPTION // Lets the user confirm or cancel the input.
        ); // Stores which button the user selected.

        if (result == JOptionPane.OK_OPTION) { // Processes the values only if the user clicked OK.
            try { // Starts code that may fail if either entry is not an integer.
                int num1 = Integer.parseInt(num1Field.getText()); // Reads and converts the first entry to an integer.
                int num2 = Integer.parseInt(num2Field.getText()); // Reads and converts the second entry to an integer.

                if (num1 == 0 && num2 == 0) { // Handles the case where a GCD is undefined for two zeros.
                    JOptionPane.showMessageDialog( // Opens a message dialog for this special case.
                        null, // Centers the message dialog on the screen.
                        "GCD is undefined for two zeros." // Explains why no GCD is shown.
                    ); // Finishes displaying the explanation.
                } else { // Finds and displays the GCD for all other pairs of integers.
                    int gcd = findGCD(Math.abs(num1), Math.abs(num2)); // Uses nonnegative values so signs do not affect the GCD.

                    JOptionPane.showMessageDialog( // Opens a dialog to display the calculated answer.
                        null, // Centers the result dialog on the screen.
                        "GCD of " + num1 + " and " + num2 + " is " + gcd // Builds the message with both inputs and their GCD.
                    ); // Finishes displaying the answer.
                } // Ends the special-case and calculation branches.

            } catch (NumberFormatException e) { // Handles text that cannot be converted to an integer.
                JOptionPane.showMessageDialog( // Opens a message dialog to explain the input problem.
                    null, // Centers the error dialog on the screen.
                    "Please enter valid integers." // Tells the user what kind of input is required.
                ); // Finishes displaying the input error.
            } // Ends the invalid-number handler.
        } // Ends processing when OK was selected; Cancel skips the calculation.
    } // Ends the main method.

    public static int findGCD(int a, int b) { // Returns the greatest common divisor using Euclid's algorithm.
        while (b != 0) { // Repeats until the current remainder is zero.
            int temp = b; // Saves the current second number before changing it.
            b = a % b; // Replaces the second number with the remainder of a divided by b.
            a = temp; // Moves the old second number into the first position.
        } // Ends when the last nonzero remainder has been reached.
        return a; // Returns the last nonzero remainder as the GCD.
    } // Ends the GCD calculation method.
} // Ends the GCD class.
