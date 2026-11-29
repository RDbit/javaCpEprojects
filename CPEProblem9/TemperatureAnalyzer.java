
// Identifies the package this class belongs to.
package CPEProblem9;

// Makes a library class available to this program.
import javax.swing.JOptionPane;

// Declares the program class.
public class TemperatureAnalyzer {

    // Defines the main method where program execution begins.
    public static void main(String[] args) {

        // Starts a code block for a class, method, condition, loop, or selection.
        int[] temperatures = {
            // Continues the current expression or declaration.
            55, 62, 68, 74, 59, 45, 41, 58, 60,
            // Continues the current expression or declaration.
            67, 65, 78, 82, 88, 91, 92, 90, 93,
            // Continues the current expression or declaration.
            87, 78, 79, 72, 68, 61, 59
        // Closes the current code block.
        };

        // Declares a variable that stores a value used by the program.
        int hotDays = 0;
        // Declares a variable that stores a value used by the program.
        int pleasantDays = 0;
        // Declares a variable that stores a value used by the program.
        int coldDays = 0;

        // Declares text used for input, choices, or output.
        String result = "DAILY TEMPERATURE REPORT\n";
        // Stores or updates a value used in the program.
        result += "============================\n";

        // Starts a code block for a class, method, condition, loop, or selection.
        for (int i = 0; i < temperatures.length; i++) {

            // Declares a variable that stores a value used by the program.
            int temperature = temperatures[i];

            // Continues the current expression or declaration.
            result += "Day " + (i + 1) + ": "
                    // Executes this operation in the current program step.
                    + temperature + " - ";

            // Starts a code block for a class, method, condition, loop, or selection.
            if (temperature >= 85) {
                // Stores or updates a value used in the program.
                result += "Hot\n";
                // Increases a counter or total by one.
                hotDays++;

            // Starts a code block for a class, method, condition, loop, or selection.
            } else if (temperature >= 60) {
                // Stores or updates a value used in the program.
                result += "Pleasant\n";
                // Increases a counter or total by one.
                pleasantDays++;

            // Starts a code block for a class, method, condition, loop, or selection.
            } else {
                // Stores or updates a value used in the program.
                result += "Cold\n";
                // Increases a counter or total by one.
                coldDays++;
            // Closes the current code block.
            }
        // Closes the current code block.
        }

        // Stores or updates a value used in the program.
        result += "\nTEMPERATURE SUMMARY\n";
        // Stores or updates a value used in the program.
        result += "============================\n";
        // Stores or updates a value used in the program.
        result += "Hot days: " + hotDays + "\n";
        // Stores or updates a value used in the program.
        result += "Pleasant days: " + pleasantDays + "\n";
        // Stores or updates a value used in the program.
        result += "Cold days: " + coldDays + "\n";
        // Stores or updates a value used in the program.
        result += "----------------------------\n";
        // Stores or updates a value used in the program.
        result += "Total days: " + temperatures.length;

        // Displays information or a result to the user.
        JOptionPane.showMessageDialog(
            // Continues the current expression or declaration.
            null,
            // Continues the current expression or declaration.
            result,
            // Continues the current expression or declaration.
            "Temperature Analyzer",
            // Continues the current expression or declaration.
            JOptionPane.INFORMATION_MESSAGE
        // Executes this operation in the current program step.
        );
    // Closes the current code block.
    }
// Closes the current code block.
}
