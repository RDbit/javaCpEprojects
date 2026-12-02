package CPEProblem1;
import javax.swing.JOptionPane;

public class createArithmeticSeq {
    public static void main(String[] args) {
        // Read the starting value and common difference.
        String first1 = JOptionPane.showInputDialog("put the first: ");
        int first = Integer.parseInt(first1);

        String diff1 = JOptionPane.showInputDialog("put the diff: ");
        int diff = Integer.parseInt(diff1);

        // Build the sequence text for the final display.
        StringBuilder ardzsgwapo = new StringBuilder("Sequence: ");

        for (int ardzs = 1; ardzs <= 16; ardzs++) {
            ardzsgwapo.append(first).append(" ");
            first += diff;
        }
        JOptionPane.showMessageDialog(null, ardzsgwapo.toString());
    }
}
