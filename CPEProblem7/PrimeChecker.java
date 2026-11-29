
// Identifies the package this class belongs to.
package CPEProblem7;

// Makes a library class available to this program.
import javax.swing.JOptionPane;

// Declares the program class.
public class PrimeChecker {
    // Defines the main method where program execution begins.
    public static void main(String[] args) {

        // Opens a dialog to collect text from the user.
        String input = JOptionPane.showInputDialog("Enter a number:");
        // Converts text input into a whole number.
        int number = Integer.parseInt(input);

        // Starts a code block for a class, method, condition, loop, or selection.
        if (number < 2) {
            // Displays information or a result to the user.
            JOptionPane.showMessageDialog(
                // Continues the current expression or declaration.
                null,
                // Continues the current expression or declaration.
                number + " is neither prime nor composite"
            // Executes this operation in the current program step.
            );
        // Starts a code block for a class, method, condition, loop, or selection.
        } else if (isPrime(number)) {
            // Displays information or a result to the user.
            JOptionPane.showMessageDialog(
                // Continues the current expression or declaration.
                null,
                // Continues the current expression or declaration.
                number + " is a prime number"
            // Executes this operation in the current program step.
            );
        // Starts a code block for a class, method, condition, loop, or selection.
        } else {
            // Displays information or a result to the user.
            JOptionPane.showMessageDialog(
                // Continues the current expression or declaration.
                null,
                // Continues the current expression or declaration.
                number + " is a composite number"
            // Executes this operation in the current program step.
            );
        // Closes the current code block.
        }
    // Closes the current code block.
    }

    // Defines a reusable method that returns true or false.
    public static boolean isPrime(int n) {

        // Starts a code block for a class, method, condition, loop, or selection.
        if (n <= 1) {
            // Returns a result to the code that called this method.
            return false;
        // Closes the current code block.
        }

        // Starts a code block for a class, method, condition, loop, or selection.
        if (n <= 3) {
            // Returns a result to the code that called this method.
            return true;
        // Closes the current code block.
        }

        // Starts a code block for a class, method, condition, loop, or selection.
        if (n % 2 == 0 || n % 3 == 0) {
            // Returns a result to the code that called this method.
            return false;
        // Closes the current code block.
        }

        // Starts a code block for a class, method, condition, loop, or selection.
        for (int i = 5; i <= n / i; i += 6) {
            // Starts a code block for a class, method, condition, loop, or selection.
            if (n % i == 0 || n % (i + 2) == 0) {
                // Returns a result to the code that called this method.
                return false;
            // Closes the current code block.
            }
        // Closes the current code block.
        }

        // Returns a result to the code that called this method.
        return true;
    // Closes the current code block.
    }
// Closes the current code block.
}
