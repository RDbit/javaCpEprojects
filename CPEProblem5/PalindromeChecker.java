package CPEProblem5; // Set this class package.
import javax.swing.JOptionPane; // Import a library feature.

public class PalindromeChecker { // Declare the program class.
    public static void main(String[] args) { // Program starts here.
        String input = JOptionPane.showInputDialog("Enter a number:"); // Ask the user for input.
        int number = Integer.parseInt(input); // Convert text to an integer.


        if (number < 0) { // Start this code block.
            JOptionPane.showMessageDialog(null, "Negative numbers are not palindromes"); // Show information to the user.
            return; // Return or end this method.
        } // Close this code block.

        String numStr = String.valueOf(number); // Store text for input or output.
        boolean isPalindrome = true; // Store a value for the calculation.

        for (int i = 0; i < numStr.length() / 2; i++) { // Start this code block.
            if (numStr.charAt(i) != numStr.charAt(numStr.length() - 1 - i)) { // Start this code block.
                isPalindrome = false; // Set or update this value.
                break; // Exit this loop or selection.
            } // Close this code block.
        } // Close this code block.

        if (isPalindrome) { // Start this code block.
            JOptionPane.showMessageDialog(null, number + " is a palindrome"); // Show information to the user.
        } else { // Start this code block.
            JOptionPane.showMessageDialog(null, number + " is not a palindrome"); // Show information to the user.
        } // Close this code block.
    } // Close this code block.
} // Close this code block.


