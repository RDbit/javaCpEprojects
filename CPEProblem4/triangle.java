package CPEProblem4; // Places this class in the CPEProblem4 package.

import javax.swing.*; // Imports Swing controls and dialogs used to get and display input.
import java.awt.GridLayout; // Imports the grid layout used to arrange the side fields.

public class triangle { // Defines the program that classifies a triangle by its side lengths.
    public static void main(String[] args) { // Java starts running the program in this method.

        JTextField side1Field = new JTextField(); // Creates a box for entering the first side length.
        JTextField side2Field = new JTextField(); // Creates a box for entering the second side length.
        JTextField side3Field = new JTextField(); // Creates a box for entering the third side length.

        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5)); // Arranges the three labels and input boxes in a grid.

        panel.add(new JLabel("Enter the first side:")); // Labels the first side input box.
        panel.add(side1Field); // Adds the first side input box to the panel.

        panel.add(new JLabel("Enter the second side:")); // Labels the second side input box.
        panel.add(side2Field); // Adds the second side input box to the panel.

        panel.add(new JLabel("Enter the third side:")); // Labels the third side input box.
        panel.add(side3Field); // Adds the third side input box to the panel.

        int result = JOptionPane.showConfirmDialog( // Shows the side-entry panel with OK and Cancel buttons.
            null, // Centers the dialog on the screen.
            panel, // Displays the panel containing all three side inputs.
            "Triangle Side Input", // Sets the dialog window title.
            JOptionPane.OK_CANCEL_OPTION // Lets the user confirm or cancel the input.
        ); // Stores which button the user selected.

        if (result == JOptionPane.OK_OPTION) { // Checks and classifies the sides only if the user clicked OK.

            double side1 = Double.parseDouble(side1Field.getText()); // Converts the first side entry to a decimal number.
            double side2 = Double.parseDouble(side2Field.getText()); // Converts the second side entry to a decimal number.
            double side3 = Double.parseDouble(side3Field.getText()); // Converts the third side entry to a decimal number.

            if (side1 > 0 && side2 > 0 && side3 > 0 && // Requires every side length to be positive.
                side1 + side2 > side3 && // Checks that the first and second sides can reach past the third.
                side1 + side3 > side2 && // Checks that the first and third sides can reach past the second.
                side2 + side3 > side1) { // Checks that the second and third sides can reach past the first.

                if (side1 == side2 && side2 == side3) { // Checks whether all three side lengths are equal.
                    JOptionPane.showMessageDialog(null, "The triangle is Equilateral"); // Reports a triangle with three equal sides.
                } else if (side1 == side2 || side2 == side3 || side1 == side3) { // Checks whether exactly two or more sides match.
                    JOptionPane.showMessageDialog(null, "The triangle is Isosceles"); // Reports a triangle with at least two equal sides.
                } else { // Runs when all three valid side lengths are different.
                    JOptionPane.showMessageDialog(null, "The triangle is Scalene"); // Reports a triangle with no equal sides.
                } // Ends the triangle-type selection.

            } else { // Runs when a side is nonpositive or the lengths violate a triangle rule.
                JOptionPane.showMessageDialog(null, "Invalid triangle: The sides don't form a valid triangle"); // Explains that the entered lengths cannot form a triangle.
            } // Ends the valid-triangle check.
        } // Ends processing if the user cancels the dialog.
    } // Ends the main method.
} // Ends the triangle class.
