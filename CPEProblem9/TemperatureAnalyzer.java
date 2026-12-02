package CPEProblem9;

import javax.swing.JOptionPane;

public class TemperatureAnalyzer {

    public static void main(String[] args) {

        // Store the daily high temperatures from the assignment.
        int[] temperatures = {
            55, 62, 68, 74, 59, 45, 41, 58, 60,
            67, 65, 78, 82, 88, 91, 92, 90, 93,
            87, 78, 79, 72, 68, 61, 59
        };

        int hotDays = 0;
        int pleasantDays = 0;
        int coldDays = 0;

        String result = "DAILY TEMPERATURE REPORT\n";
        result += "============================\n";

        // Classify each day and update its category count.
        for (int i = 0; i < temperatures.length; i++) {

            int temperature = temperatures[i];

            result += "Day " + (i + 1) + ": "
                    + temperature + " - ";

            // Use the cutoffs: hot is 85+, pleasant is 60–84, and cold is below 60.
            if (temperature >= 85) {
                result += "Hot\n";
                hotDays++;

            } else if (temperature >= 60) {
                result += "Pleasant\n";
                pleasantDays++;

            } else {
                result += "Cold\n";
                coldDays++;
            }
        }

        // Add the category counts and total days to the report.
        result += "\nTEMPERATURE SUMMARY\n";
        result += "============================\n";
        result += "Hot days: " + hotDays + "\n";
        result += "Pleasant days: " + pleasantDays + "\n";
        result += "Cold days: " + coldDays + "\n";
        result += "----------------------------\n";
        result += "Total days: " + temperatures.length;

        JOptionPane.showMessageDialog(
            null,
            result,
            "Temperature Analyzer",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}
