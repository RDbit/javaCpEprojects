
// Identifies the package this class belongs to.
package CPEProblem4;

// Makes a library class available to this program.
import javax.swing.*;
// Makes a library class available to this program.
import java.awt.GridLayout;

// Declares the program class.
public class triangle {
    // Defines the main method where program execution begins.
    public static void main(String[] args) {

        // Stores or updates a value used in the program.
        JTextField side1Field = new JTextField();
        // Stores or updates a value used in the program.
        JTextField side2Field = new JTextField();
        // Stores or updates a value used in the program.
        JTextField side3Field = new JTextField();

        // Stores or updates a value used in the program.
        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));

        // Executes this operation in the current program step.
        panel.add(new JLabel("Enter the first side:"));
        // Executes this operation in the current program step.
        panel.add(side1Field);

        // Executes this operation in the current program step.
        panel.add(new JLabel("Enter the second side:"));
        // Executes this operation in the current program step.
        panel.add(side2Field);

        // Executes this operation in the current program step.
        panel.add(new JLabel("Enter the third side:"));
        // Executes this operation in the current program step.
        panel.add(side3Field);

        // Shows the input panel and records confirm or cancel.
        int result = JOptionPane.showConfirmDialog(
            // Continues the current expression or declaration.
            null,
            // Continues the current expression or declaration.
            panel,
            // Continues the current expression or declaration.
            "Triangle Side Input",
            // Continues the current expression or declaration.
            JOptionPane.OK_CANCEL_OPTION
        // Executes this operation in the current program step.
        );

        // Starts a code block for a class, method, condition, loop, or selection.
        if (result == JOptionPane.OK_OPTION) {

            // Converts text input into a decimal number.
            double side1 = Double.parseDouble(side1Field.getText());
            // Converts text input into a decimal number.
            double side2 = Double.parseDouble(side2Field.getText());
            // Converts text input into a decimal number.
            double side3 = Double.parseDouble(side3Field.getText());

            // Checks whether this condition is true before choosing a branch.
            if (side1 > 0 && side2 > 0 && side3 > 0 &&
                // Continues the current expression or declaration.
                side1 + side2 > side3 &&
                // Continues the current expression or declaration.
                side1 + side3 > side2 &&
                // Starts a code block for a class, method, condition, loop, or selection.
                side2 + side3 > side1) {

                // Starts a code block for a class, method, condition, loop, or selection.
                if (side1 == side2 && side2 == side3) {
                    // Displays information or a result to the user.
                    JOptionPane.showMessageDialog(null, "The triangle is Equilateral");
                // Starts a code block for a class, method, condition, loop, or selection.
                } else if (side1 == side2 || side2 == side3 || side1 == side3) {
                    // Displays information or a result to the user.
                    JOptionPane.showMessageDialog(null, "The triangle is Isosceles");
                // Starts a code block for a class, method, condition, loop, or selection.
                } else {
                    // Displays information or a result to the user.
                    JOptionPane.showMessageDialog(null, "The triangle is Scalene");
                // Closes the current code block.
                }

            // Starts a code block for a class, method, condition, loop, or selection.
            } else {
                // Displays information or a result to the user.
                JOptionPane.showMessageDialog(null, "Invalid triangle: The sides don't form a valid triangle");
            // Closes the current code block.
            }
        // Closes the current code block.
        }
    // Closes the current code block.
    }
// Closes the current code block.
}
