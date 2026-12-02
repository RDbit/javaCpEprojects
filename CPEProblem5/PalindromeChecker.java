package CPEProblem5; // Places this class in the CPEProblem5 package.
import javax.swing.JOptionPane; // Provides popup dialogs for number input and results.

public class PalindromeChecker { // Defines the program that checks whether a number is a palindrome.
    public static void main(String[] args) { // Java begins running the program in this method.
        String input = JOptionPane.showInputDialog("Enter a number:"); // Prompts the user to enter a number to check.
        int number = Integer.parseInt(input); // Converts the entered text into an integer.

        if (number < 0) { // Rejects negative numbers, which this program does not treat as palindromes.
            JOptionPane.showMessageDialog(null, "Negative numbers are not palindromes"); // Explains why a negative input is rejected.
            return; // Ends the program before checking the negative number.
        } // Ends the negative-number check.

        String numStr = String.valueOf(number); // Converts the number to text so its digits can be compared.
        boolean isPalindrome = true; // Assumes the number is a palindrome until a mismatch is found.

        for (int i = 0; i < numStr.length() / 2; i++) { // Checks matching digit pairs from the outside toward the middle.
            if (numStr.charAt(i) != numStr.charAt(numStr.length() - 1 - i)) { // Compares the current digit with its opposite-end digit.
                isPalindrome = false; // Marks the number as not a palindrome after finding a mismatch.
                break; // Stops checking because one mismatch is enough to disprove a palindrome.
            } // Ends the digit-pair comparison.
        } // Ends the loop after all needed digit pairs are checked.

        if (isPalindrome) { // Chooses the result message based on the digit comparisons.
            JOptionPane.showMessageDialog(null, number + " is a palindrome"); // Displays that the number reads the same in reverse.
        } else { // Runs when at least one pair of digits did not match.
            JOptionPane.showMessageDialog(null, number + " is not a palindrome"); // Displays that the number differs when reversed.
        } // Ends the result selection.
    } // Ends the main method.
} // Ends the PalindromeChecker class.
