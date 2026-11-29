package CPEProblem9; // Places this class in the CPEProblem9 package.

import javax.swing.JOptionPane; // Provides the popup dialog used to show the report.

public class TemperatureAnalyzer { // Defines the program that classifies daily temperatures.

    public static void main(String[] args) { // Java starts running the program in this method.

        int[] temperatures = { // Stores the 25 daily high temperatures from the assignment.
            55, 62, 68, 74, 59, 45, 41, 58, 60, // First nine temperatures in the sample data.
            67, 65, 78, 82, 88, 91, 92, 90, 93, // Next nine temperatures in the sample data.
            87, 78, 79, 72, 68, 61, 59 // Final seven temperatures in the sample data.
        }; // Finishes the temperature array.

        int hotDays = 0; // Starts the counter for temperatures of 85 degrees or higher.
        int pleasantDays = 0; // Starts the counter for temperatures from 60 through 84.
        int coldDays = 0; // Starts the counter for temperatures below 60.

        String result = "DAILY TEMPERATURE REPORT\n"; // Starts the text that will list each day's category.
        result += "============================\n"; // Adds a divider below the report heading.

        for (int i = 0; i < temperatures.length; i++) { // Visits each temperature in the array once.

            int temperature = temperatures[i]; // Gets the temperature for the current day.

            result += "Day " + (i + 1) + ": " // Adds the current day number to the report; i starts at zero.
                    + temperature + " - "; // Adds that day's temperature before its category.

            if (temperature >= 85) { // Checks whether the day is hot (85 degrees or higher).
                result += "Hot\n"; // Labels the day as hot in the report.
                hotDays++; // Increases the hot-day count by one.

            } else if (temperature >= 60) { // If not hot, checks whether it is at least 60 (pleasant).
                result += "Pleasant\n"; // Labels the day as pleasant in the report.
                pleasantDays++; // Increases the pleasant-day count by one.

            } else { // The remaining temperatures are below 60, so the day is cold.
                result += "Cold\n"; // Labels the day as cold in the report.
                coldDays++; // Increases the cold-day count by one.
            } // Ends the temperature category decision.
        } // Ends the loop after every day has been processed.

        result += "\nTEMPERATURE SUMMARY\n"; // Starts the section that shows category totals.
        result += "============================\n"; // Adds a divider under the summary heading.
        result += "Hot days: " + hotDays + "\n"; // Adds the number of hot days to the report.
        result += "Pleasant days: " + pleasantDays + "\n"; // Adds the number of pleasant days.
        result += "Cold days: " + coldDays + "\n"; // Adds the number of cold days.
        result += "----------------------------\n"; // Separates the category counts from the overall count.
        result += "Total days: " + temperatures.length; // Adds the number of temperatures in the array.

        JOptionPane.showMessageDialog( // Opens a dialog to display the finished report.
            null, // Centers the dialog on the screen.
            result, // Provides all report text for the dialog to display.
            "Temperature Analyzer", // Sets the title shown on the dialog.
            JOptionPane.INFORMATION_MESSAGE // Displays the dialog with an information icon.
        ); // Finishes displaying the report.
    } // Ends the main method.
} // Ends the TemperatureAnalyzer class.
