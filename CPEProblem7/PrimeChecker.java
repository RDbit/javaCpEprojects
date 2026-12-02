package CPEProblem7; // Places this class in the CPEProblem7 package.

import javax.swing.JOptionPane; // Provides popup dialogs for input and output.

public class PrimeChecker { // Defines the program that classifies a number as prime or composite.
    public static void main(String[] args) { // Java starts running the program in this method.

        String input = JOptionPane.showInputDialog("Enter a number:"); // Prompts the user to enter a number.
        int number = Integer.parseInt(input); // Converts the entered text into an integer.

        if (number < 2) { // Numbers below two are neither prime nor composite.
            JOptionPane.showMessageDialog( // Opens a dialog to show the classification.
                null, // Centers the message dialog on the screen.
                number + " is neither prime nor composite" // Builds the message for values below two.
            ); // Finishes displaying the message.
        } else if (isPrime(number)) { // Tests the number and checks whether it is prime.
            JOptionPane.showMessageDialog( // Opens a dialog to show the classification.
                null, // Centers the message dialog on the screen.
                number + " is a prime number" // Builds the message for a prime number.
            ); // Finishes displaying the message.
        } else { // Runs when the number is at least two but is not prime.
            JOptionPane.showMessageDialog( // Opens a dialog to show the classification.
                null, // Centers the message dialog on the screen.
                number + " is a composite number" // Builds the message for a composite number.
            ); // Finishes displaying the message.
        } // Ends the prime/composite result selection.
    } // Ends the main method.

    public static boolean isPrime(int n) { // Returns true when n has no divisors other than one and itself.

        if (n <= 1) { // Checks the values that are not prime.
            return false; // Reports that numbers at or below one are not prime.
        } // Ends the small-number check.

        if (n <= 3) { // Checks the remaining small values two and three.
            return true; // Two and three are both prime numbers.
        } // Ends the small-prime check.

        if (n % 2 == 0 || n % 3 == 0) { // Checks for divisibility by two or three.
            return false; // A divisible number has a factor other than one and itself.
        } // Ends the divisibility check for two and three.

        for (int i = 5; i <= n / i; i += 6) { // Checks factors up to the square root, stepping through 6k-1 candidates.
            if (n % i == 0 || n % (i + 2) == 0) { // Tests both numbers around each multiple of six.
                return false; // A matching factor means n is composite.
            } // Ends the factor check for this loop step.
        } // Ends factor checking when no more possible divisors remain.

        return true; // No factor was found, so n is prime.
    } // Ends the prime-checking method.
} // Ends the PrimeChecker class.
