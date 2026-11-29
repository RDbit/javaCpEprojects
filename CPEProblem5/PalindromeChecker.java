// Identifies the package this class belongs to.
package CPEProblem5;
// Makes a library class available to this program.
import javax.swing.JOptionPane;

// Declares the program class.
public class PalindromeChecker {
    // Defines the main method where program execution begins.
    public static void main(String[] args) {
        // Opens a dialog to collect text from the user.
        String input = JOptionPane.showInputDialog("Enter a number:");
        // Converts text input into a whole number.
        int number = Integer.parseInt(input);
        
        
        // Starts a code block for a class, method, condition, loop, or selection.
        if (number < 0) {
            // Displays information or a result to the user.
            JOptionPane.showMessageDialog(null, "Negative numbers are not palindromes");
            // Ends the current method without a result.
            return;
        // Closes the current code block.
        }
        
        // Declares text used for input, choices, or output.
        String numStr = String.valueOf(number);
        // Declares a variable that stores a value used by the program.
        boolean isPalindrome = true;
        
        // Starts a code block for a class, method, condition, loop, or selection.
        for (int i = 0; i < numStr.length() / 2; i++) {
            // Starts a code block for a class, method, condition, loop, or selection.
            if (numStr.charAt(i) != numStr.charAt(numStr.length() - 1 - i)) {
                // Stores or updates a value used in the program.
                isPalindrome = false;
                // Exits the current loop or selection branch.
                break;
            // Closes the current code block.
            }
        // Closes the current code block.
        }
        
        // Starts a code block for a class, method, condition, loop, or selection.
        if (isPalindrome) {
            // Displays information or a result to the user.
            JOptionPane.showMessageDialog(null, number + " is a palindrome");
        // Starts a code block for a class, method, condition, loop, or selection.
        } else {
            // Displays information or a result to the user.
            JOptionPane.showMessageDialog(null, number + " is not a palindrome");
        // Closes the current code block.
        }
    // Closes the current code block.
    }
// Closes the current code block.
}


