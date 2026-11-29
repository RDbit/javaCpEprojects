// Identifies the package this class belongs to.
package CPEProblem1;
// Makes a library class available to this program.
import javax.swing.JOptionPane;

// Declares the program class.
public class createArithmeticSeq{
    // Defines the main method where program execution begins.
    public static void main(String[] args){
        // Opens a dialog to collect text from the user.
        String first1 = JOptionPane.showInputDialog("put the first: ");
        // Converts text input into a whole number.
        int first = Integer.parseInt(first1);

        // Opens a dialog to collect text from the user.
        String diff1 = JOptionPane.showInputDialog("put the diff: ");
        // Converts text input into a whole number.
        int diff = Integer.parseInt(diff1);

        // Creates a text builder for assembling output.
        StringBuilder ardzsgwapo = new StringBuilder("Sequence: ");

        // Starts a code block for a class, method, condition, loop, or selection.
        for (int ardzs = 1; ardzs <= 16; ardzs++){
            // Executes this operation in the current program step.
            ardzsgwapo.append(first).append(" ");
            // Stores or updates a value used in the program.
            first += diff;
        // Closes the current code block.
        }
        // Displays information or a result to the user.
        JOptionPane.showMessageDialog(null, ardzsgwapo.toString());
    // Closes the current code block.
    }
// Closes the current code block.
}
