package CPEProblem5;
import javax.swing.JOptionPane;

public class PalindromeChecker {
    public static void main(String[] args) {
        // Read the number and convert it to text for digit comparisons.
        String input = JOptionPane.showInputDialog("Enter a number:");
        int number = Integer.parseInt(input);

        if (number < 0) {
            JOptionPane.showMessageDialog(null, "Negative numbers are not palindromes");
            return;
        }

        String numStr = String.valueOf(number);
        boolean isPalindrome = true;

        // Compare digit pairs from the outside toward the middle.
        for (int i = 0; i < numStr.length() / 2; i++) {
            if (numStr.charAt(i) != numStr.charAt(numStr.length() - 1 - i)) {
                isPalindrome = false;
                break;
            }
        }

        // Display whether the number reads the same in reverse.
        if (isPalindrome) {
            JOptionPane.showMessageDialog(null, number + " is a palindrome");
        } else {
            JOptionPane.showMessageDialog(null, number + " is not a palindrome");
        }
    }
}
