
package CPEProblem9; // Set this class package.

import javax.swing.JOptionPane; // Import a library feature.

public class TemperatureAnalyzer { // Declare the program class.

    public static void main(String[] args) { // Program starts here.

        int[] temperatures = { // Start this code block.
            55, 62, 68, 74, 59, 45, 41, 58, 60, // Continue the method arguments.
            67, 65, 78, 82, 88, 91, 92, 90, 93, // Continue the method arguments.
            87, 78, 79, 72, 68, 61, 59 // Continue this expression.
        }; // Perform this program step.

        int hotDays = 0; // Store a value for the calculation.
        int pleasantDays = 0; // Store a value for the calculation.
        int coldDays = 0; // Store a value for the calculation.

        String result = "DAILY TEMPERATURE REPORT\n"; // Store text for input or output.
        result += "============================\n"; // Add this value to the running total.

        for (int i = 0; i < temperatures.length; i++) { // Start this code block.

            int temperature = temperatures[i]; // Store a value for the calculation.

            result += "Day " + (i + 1) + ": " // Add this value to the running total.
                    + temperature + " - "; // Perform this program step.

            if (temperature >= 85) { // Start this code block.
                result += "Hot\n"; // Add this value to the running total.
                hotDays++; // Increase the counter by one.

            } else if (temperature >= 60) { // Start this code block.
                result += "Pleasant\n"; // Add this value to the running total.
                pleasantDays++; // Increase the counter by one.

            } else { // Start this code block.
                result += "Cold\n"; // Add this value to the running total.
                coldDays++; // Increase the counter by one.
            } // Close this code block.
        } // Close this code block.

        result += "\nTEMPERATURE SUMMARY\n"; // Add this value to the running total.
        result += "============================\n"; // Add this value to the running total.
        result += "Hot days: " + hotDays + "\n"; // Add this value to the running total.
        result += "Pleasant days: " + pleasantDays + "\n"; // Add this value to the running total.
        result += "Cold days: " + coldDays + "\n"; // Add this value to the running total.
        result += "----------------------------\n"; // Add this value to the running total.
        result += "Total days: " + temperatures.length; // Add this value to the running total.

        JOptionPane.showMessageDialog( // Show information to the user.
            null, // Continue the method arguments.
            result, // Continue the method arguments.
            "Temperature Analyzer", // Continue the method arguments.
            JOptionPane.INFORMATION_MESSAGE // Use a Swing dialog option.
        ); // Perform this program step.
    } // Close this code block.
} // Close this code block.
