
package CPEProblem8; // Set this class package.

import javax.swing.*; // Import a library feature.
import java.awt.GridLayout; // Import a library feature.

public class GCD { // Declare the program class.
    public static void main(String[] args) { // Program starts here.

        JTextField num1Field = new JTextField(); // Create a text input field.
        JTextField num2Field = new JTextField(); // Create a text input field.

        JPanel panel = new JPanel(new GridLayout(2, 2, 5, 5)); // Create a panel for the inputs.

        panel.add(new JLabel("Enter first integer:")); // Add a control to the panel.
        panel.add(num1Field); // Add a control to the panel.

        panel.add(new JLabel("Enter second integer:")); // Add a control to the panel.
        panel.add(num2Field); // Add a control to the panel.

        int result = JOptionPane.showConfirmDialog( // Show the input dialog.
            null, // Continue the method arguments.
            panel, // Continue the method arguments.
            "GCD Calculator", // Continue the method arguments.
            JOptionPane.OK_CANCEL_OPTION // Use a Swing dialog option.
        ); // Perform this program step.

        if (result == JOptionPane.OK_OPTION) { // Start this code block.
            try { // Start this code block.
                int num1 = Integer.parseInt(num1Field.getText()); // Convert text to an integer.
                int num2 = Integer.parseInt(num2Field.getText()); // Convert text to an integer.

                if (num1 == 0 && num2 == 0) { // Start this code block.
                    JOptionPane.showMessageDialog( // Show information to the user.
                        null, // Continue the method arguments.
                        "GCD is undefined for two zeros." // Continue this expression.
                    ); // Perform this program step.
                } else { // Start this code block.
                    int gcd = findGCD(Math.abs(num1), Math.abs(num2)); // Store a value for the calculation.

                    JOptionPane.showMessageDialog( // Show information to the user.
                        null, // Continue the method arguments.
                        "GCD of " + num1 + " and " + num2 + " is " + gcd // Continue this expression.
                    ); // Perform this program step.
                } // Close this code block.

            } catch (NumberFormatException e) { // Start this code block.
                JOptionPane.showMessageDialog( // Show information to the user.
                    null, // Continue the method arguments.
                    "Please enter valid integers." // Continue this expression.
                ); // Perform this program step.
            } // Close this code block.
        } // Close this code block.
    } // Close this code block.

    public static int findGCD(int a, int b) { // Declare a reusable method.
        while (b != 0) { // Start this code block.
            int temp = b; // Store a value for the calculation.
            b = a % b; // Set or update this value.
            a = temp; // Set or update this value.
        } // Close this code block.
        return a; // Return or end this method.
    } // Close this code block.
} // Close this code block.
