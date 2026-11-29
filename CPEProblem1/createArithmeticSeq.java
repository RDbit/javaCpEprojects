package CPEProblem1; // Set this class package.
import javax.swing.JOptionPane; // Import a library feature.

public class createArithmeticSeq{ // Declare the program class.
    public static void main(String[] args){ // Program starts here.
        String first1 = JOptionPane.showInputDialog("put the first: "); // Ask the user for input.
        int first = Integer.parseInt(first1); // Convert text to an integer.

        String diff1 = JOptionPane.showInputDialog("put the diff: "); // Ask the user for input.
        int diff = Integer.parseInt(diff1); // Convert text to an integer.

        StringBuilder ardzsgwapo = new StringBuilder("Sequence: "); // Create text to build the result.

        for (int ardzs = 1; ardzs <= 16; ardzs++){ // Start this code block.
            ardzsgwapo.append(first).append(" "); // Perform this program step.
            first += diff; // Add this value to the running total.
        } // Close this code block.
        JOptionPane.showMessageDialog(null, ardzsgwapo.toString()); // Show information to the user.
    } // Close this code block.
} // Close this code block.
