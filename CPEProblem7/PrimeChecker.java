package CPEProblem7;

import javax.swing.JOptionPane;

public class PrimeChecker {
    public static void main(String[] args) {

        String input = JOptionPane.showInputDialog("Enter a number:");
        int number = Integer.parseInt(input);

        // Values below two are neither prime nor composite.
        if (number < 2) {
            JOptionPane.showMessageDialog(
                null,
                number + " is neither prime nor composite"
            );
        } else if (isPrime(number)) {
            JOptionPane.showMessageDialog(
                null,
                number + " is a prime number"
            );
        } else {
            JOptionPane.showMessageDialog(
                null,
                number + " is a composite number"
            );
        }
    }

    // Check possible factors only up to the square root.
    public static boolean isPrime(int n) {

        if (n <= 1) {
            return false;
        }

        if (n <= 3) {
            return true;
        }

        if (n % 2 == 0 || n % 3 == 0) {
            return false;
        }

        // Test remaining possible factors after checking multiples of 2 and 3.
        for (int i = 5; i <= n / i; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }

        return true;
    }
}
