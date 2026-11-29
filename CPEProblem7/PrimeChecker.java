
package CPEProblem7; // Set this class package.

import javax.swing.JOptionPane; // Import a library feature.

public class PrimeChecker { // Declare the program class.
    public static void main(String[] args) { // Program starts here.

        String input = JOptionPane.showInputDialog("Enter a number:"); // Ask the user for input.
        int number = Integer.parseInt(input); // Convert text to an integer.

        if (number < 2) { // Start this code block.
            JOptionPane.showMessageDialog( // Show information to the user.
                null, // Continue the method arguments.
                number + " is neither prime nor composite" // Continue this expression.
            ); // Perform this program step.
        } else if (isPrime(number)) { // Start this code block.
            JOptionPane.showMessageDialog( // Show information to the user.
                null, // Continue the method arguments.
                number + " is a prime number" // Continue this expression.
            ); // Perform this program step.
        } else { // Start this code block.
            JOptionPane.showMessageDialog( // Show information to the user.
                null, // Continue the method arguments.
                number + " is a composite number" // Continue this expression.
            ); // Perform this program step.
        } // Close this code block.
    } // Close this code block.

    public static boolean isPrime(int n) { // Declare a reusable method.

        if (n <= 1) { // Start this code block.
            return false; // Return or end this method.
        } // Close this code block.

        if (n <= 3) { // Start this code block.
            return true; // Return or end this method.
        } // Close this code block.

        if (n % 2 == 0 || n % 3 == 0) { // Start this code block.
            return false; // Return or end this method.
        } // Close this code block.

        for (int i = 5; i <= n / i; i += 6) { // Start this code block.
            if (n % i == 0 || n % (i + 2) == 0) { // Start this code block.
                return false; // Return or end this method.
            } // Close this code block.
        } // Close this code block.

        return true; // Return or end this method.
    } // Close this code block.
} // Close this code block.
