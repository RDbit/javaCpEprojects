
package CPEProblem6; // Set this class package.

import javax.swing.*; // Import a library feature.
import java.awt.GridLayout; // Import a library feature.

public class DayNumberCalculator { // Declare the program class.

    public static void main(String[] args) { // Program starts here.

        JTextField monthField = new JTextField(); // Create a text input field.
        JTextField dayField = new JTextField(); // Create a text input field.
        JTextField yearField = new JTextField(); // Create a text input field.

        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5)); // Create a panel for the inputs.

        panel.add(new JLabel("Enter month (1-12):")); // Add a control to the panel.
        panel.add(monthField); // Add a control to the panel.

        panel.add(new JLabel("Enter day:")); // Add a control to the panel.
        panel.add(dayField); // Add a control to the panel.

        panel.add(new JLabel("Enter year:")); // Add a control to the panel.
        panel.add(yearField); // Add a control to the panel.

        int result = JOptionPane.showConfirmDialog( // Show the input dialog.
            null, // Continue the method arguments.
            panel, // Continue the method arguments.
            "Day Number Calculator", // Continue the method arguments.
            JOptionPane.OK_CANCEL_OPTION // Use a Swing dialog option.
        ); // Perform this program step.

        if (result == JOptionPane.OK_OPTION) { // Start this code block.

            try { // Start this code block.
                int month = Integer.parseInt(monthField.getText()); // Convert text to an integer.
                int day = Integer.parseInt(dayField.getText()); // Convert text to an integer.
                int year = Integer.parseInt(yearField.getText()); // Convert text to an integer.

                int dayNumber = calculateDayNumber(month, day, year); // Store a value for the calculation.

                if (dayNumber == -1) { // Start this code block.
                    JOptionPane.showMessageDialog( // Show information to the user.
                        null, // Continue the method arguments.
                        "Invalid date!\nPlease enter a valid date." // Continue this expression.
                    ); // Perform this program step.
                } else { // Start this code block.
                    JOptionPane.showMessageDialog( // Show information to the user.
                        null, // Continue the method arguments.
                        "Date: " + month + "/" + day + "/" + year // Continue this expression.
                        + "\nDay Number: " + dayNumber // Continue this expression.
                        + "\nLeap Year: " + (isLeapYear(year) ? "Yes" : "No") // Continue this expression.
                    ); // Perform this program step.
                } // Close this code block.

            } catch (NumberFormatException e) { // Start this code block.
                JOptionPane.showMessageDialog(null, "Please enter integers only."); // Show information to the user.
            } // Close this code block.
        } // Close this code block.
    } // Close this code block.

    public static int calculateDayNumber(int month, int day, int year) { // Declare a reusable method.

        int[] daysInMonth = { // Start this code block.
            31, 28, 31, 30, 31, 30, // Continue the method arguments.
            31, 31, 30, 31, 30, 31 // Continue this expression.
        }; // Perform this program step.

        if (year < 1 || month < 1 || month > 12) { // Start this code block.
            return -1; // Return or end this method.
        } // Close this code block.

        if (isLeapYear(year)) { // Start this code block.
            daysInMonth[1] = 29; // Set or update this value.
        } // Close this code block.

        if (day < 1 || day > daysInMonth[month - 1]) { // Start this code block.
            return -1; // Return or end this method.
        } // Close this code block.

        int totalDays = 0; // Store a value for the calculation.

        for (int i = 0; i < month - 1; i++) { // Start this code block.
            totalDays += daysInMonth[i]; // Add this value to the running total.
        } // Close this code block.

        totalDays += day; // Add this value to the running total.

        return totalDays; // Return or end this method.
    } // Close this code block.

    public static boolean isLeapYear(int year) { // Declare a reusable method.
        return (year % 4 == 0 && year % 100 != 0) // Return or end this method.
                || (year % 400 == 0); // Set or update this value.
    } // Close this code block.
} // Close this code block.
