package CPEProblem1; // Places this class in the CPEProblem1 package.
import javax.swing.JOptionPane; // Provides popup dialogs for entering values and showing the sequence.

public class createArithmeticSeq { // Defines the program that displays an arithmetic sequence.
    public static void main(String[] args) { // Java starts running the program in this method.
        String first1 = JOptionPane.showInputDialog("put the first: "); // Prompts the user to enter the first sequence value.
        int first = Integer.parseInt(first1); // Converts the entered first value from text to an integer.

        String diff1 = JOptionPane.showInputDialog("put the diff: "); // Prompts the user to enter the common difference.
        int diff = Integer.parseInt(diff1); // Converts the entered difference from text to an integer.

        StringBuilder ardzsgwapo = new StringBuilder("Sequence: "); // Starts building the sequence output as text.

        for (int ardzs = 1; ardzs <= 16; ardzs++) { // Repeats 16 times to produce 16 terms.
            ardzsgwapo.append(first).append(" "); // Adds the current term and a space to the output text.
            first += diff; // Calculates the next term by adding the common difference.
        } // Ends after all 16 terms have been added.
        JOptionPane.showMessageDialog(null, ardzsgwapo.toString()); // Displays the completed sequence in a popup dialog.
    } // Ends the main method.
} // Ends the createArithmeticSeq class.
