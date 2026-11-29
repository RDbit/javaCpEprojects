
// Identifies the package this class belongs to.
package CPEProblem8;

// Makes a library class available to this program.
import javax.swing.*;
// Makes a library class available to this program.
import java.awt.GridLayout;

// Declares the program class.
public class GCD {
    // Defines the main method where program execution begins.
    public static void main(String[] args) {

        // Stores or updates a value used in the program.
        JTextField num1Field = new JTextField();
        // Stores or updates a value used in the program.
        JTextField num2Field = new JTextField();

        // Stores or updates a value used in the program.
        JPanel panel = new JPanel(new GridLayout(2, 2, 5, 5));

        // Executes this operation in the current program step.
        panel.add(new JLabel("Enter first integer:"));
        // Executes this operation in the current program step.
        panel.add(num1Field);

        // Executes this operation in the current program step.
        panel.add(new JLabel("Enter second integer:"));
        // Executes this operation in the current program step.
        panel.add(num2Field);

        // Shows the input panel and records confirm or cancel.
        int result = JOptionPane.showConfirmDialog(
            // Continues the current expression or declaration.
            null,
            // Continues the current expression or declaration.
            panel,
            // Continues the current expression or declaration.
            "GCD Calculator",
            // Continues the current expression or declaration.
            JOptionPane.OK_CANCEL_OPTION
        // Executes this operation in the current program step.
        );

        // Starts a code block for a class, method, condition, loop, or selection.
        if (result == JOptionPane.OK_OPTION) {
            // Starts a code block for a class, method, condition, loop, or selection.
            try {
                // Converts text input into a whole number.
                int num1 = Integer.parseInt(num1Field.getText());
                // Converts text input into a whole number.
                int num2 = Integer.parseInt(num2Field.getText());

                // Starts a code block for a class, method, condition, loop, or selection.
                if (num1 == 0 && num2 == 0) {
                    // Displays information or a result to the user.
                    JOptionPane.showMessageDialog(
                        // Continues the current expression or declaration.
                        null,
                        // Continues the current expression or declaration.
                        "GCD is undefined for two zeros."
                    // Executes this operation in the current program step.
                    );
                // Starts a code block for a class, method, condition, loop, or selection.
                } else {
                    // Declares a variable that stores a value used by the program.
                    int gcd = findGCD(Math.abs(num1), Math.abs(num2));

                    // Displays information or a result to the user.
                    JOptionPane.showMessageDialog(
                        // Continues the current expression or declaration.
                        null,
                        // Continues the current expression or declaration.
                        "GCD of " + num1 + " and " + num2 + " is " + gcd
                    // Executes this operation in the current program step.
                    );
                // Closes the current code block.
                }

            // Starts a code block for a class, method, condition, loop, or selection.
            } catch (NumberFormatException e) {
                // Displays information or a result to the user.
                JOptionPane.showMessageDialog(
                    // Continues the current expression or declaration.
                    null,
                    // Continues the current expression or declaration.
                    "Please enter valid integers."
                // Executes this operation in the current program step.
                );
            // Closes the current code block.
            }
        // Closes the current code block.
        }
    // Closes the current code block.
    }

    // Defines a reusable method that calculates and returns an integer.
    public static int findGCD(int a, int b) {
        // Starts a code block for a class, method, condition, loop, or selection.
        while (b != 0) {
            // Declares a variable that stores a value used by the program.
            int temp = b;
            // Stores or updates a value used in the program.
            b = a % b;
            // Stores or updates a value used in the program.
            a = temp;
        // Closes the current code block.
        }
        // Returns a result to the code that called this method.
        return a;
    // Closes the current code block.
    }
// Closes the current code block.
}
