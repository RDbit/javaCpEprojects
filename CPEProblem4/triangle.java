
package CPEProblem4; // Set this class package.

import javax.swing.*; // Import a library feature.
import java.awt.GridLayout; // Import a library feature.

public class triangle { // Declare the program class.
    public static void main(String[] args) { // Program starts here.

        JTextField side1Field = new JTextField(); // Create a text input field.
        JTextField side2Field = new JTextField(); // Create a text input field.
        JTextField side3Field = new JTextField(); // Create a text input field.

        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5)); // Create a panel for the inputs.

        panel.add(new JLabel("Enter the first side:")); // Add a control to the panel.
        panel.add(side1Field); // Add a control to the panel.

        panel.add(new JLabel("Enter the second side:")); // Add a control to the panel.
        panel.add(side2Field); // Add a control to the panel.

        panel.add(new JLabel("Enter the third side:")); // Add a control to the panel.
        panel.add(side3Field); // Add a control to the panel.

        int result = JOptionPane.showConfirmDialog( // Show the input dialog.
            null, // Continue the method arguments.
            panel, // Continue the method arguments.
            "Triangle Side Input", // Continue the method arguments.
            JOptionPane.OK_CANCEL_OPTION // Use a Swing dialog option.
        ); // Perform this program step.

        if (result == JOptionPane.OK_OPTION) { // Start this code block.

            double side1 = Double.parseDouble(side1Field.getText()); // Convert text to a decimal.
            double side2 = Double.parseDouble(side2Field.getText()); // Convert text to a decimal.
            double side3 = Double.parseDouble(side3Field.getText()); // Convert text to a decimal.

            if (side1 > 0 && side2 > 0 && side3 > 0 && // Check this condition.
                side1 + side2 > side3 && // Continue this expression.
                side1 + side3 > side2 && // Continue this expression.
                side2 + side3 > side1) { // Start this code block.

                if (side1 == side2 && side2 == side3) { // Start this code block.
                    JOptionPane.showMessageDialog(null, "The triangle is Equilateral"); // Show information to the user.
                } else if (side1 == side2 || side2 == side3 || side1 == side3) { // Start this code block.
                    JOptionPane.showMessageDialog(null, "The triangle is Isosceles"); // Show information to the user.
                } else { // Start this code block.
                    JOptionPane.showMessageDialog(null, "The triangle is Scalene"); // Show information to the user.
                } // Close this code block.

            } else { // Start this code block.
                JOptionPane.showMessageDialog(null, "Invalid triangle: The sides don't form a valid triangle"); // Show information to the user.
            } // Close this code block.
        } // Close this code block.
    } // Close this code block.
} // Close this code block.
