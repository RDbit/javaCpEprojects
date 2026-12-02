package CPEProblem6; // Places this class in the CPEProblem6 package.

import javax.swing.*; // Imports Swing controls and dialog tools for date input and output.
import java.awt.GridLayout; // Imports the grid layout used to arrange date fields.

public class DayNumberCalculator { // Defines the program that finds a date's day number in its year.

    public static void main(String[] args) { // Java starts running the program in this method.

        JTextField monthField = new JTextField(); // Creates a box for entering the month number.
        JTextField dayField = new JTextField(); // Creates a box for entering the day of the month.
        JTextField yearField = new JTextField(); // Creates a box for entering the year.

        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5)); // Arranges the three labels and fields in two columns.

        panel.add(new JLabel("Enter month (1-12):")); // Labels the month input field.
        panel.add(monthField); // Adds the month input field to the panel.

        panel.add(new JLabel("Enter day:")); // Labels the day input field.
        panel.add(dayField); // Adds the day input field to the panel.

        panel.add(new JLabel("Enter year:")); // Labels the year input field.
        panel.add(yearField); // Adds the year input field to the panel.

        int result = JOptionPane.showConfirmDialog( // Shows the date input panel with OK and Cancel buttons.
            null, // Centers the dialog on the screen.
            panel, // Displays the panel containing the date inputs.
            "Day Number Calculator", // Sets the dialog window title.
            JOptionPane.OK_CANCEL_OPTION // Lets the user confirm the date or cancel.
        ); // Stores the button choice made by the user.

        if (result == JOptionPane.OK_OPTION) { // Processes the date only if the user clicked OK.

            try { // Handles entries that may not be valid integers.
                int month = Integer.parseInt(monthField.getText()); // Converts the month entry to an integer.
                int day = Integer.parseInt(dayField.getText()); // Converts the day entry to an integer.
                int year = Integer.parseInt(yearField.getText()); // Converts the year entry to an integer.

                int dayNumber = calculateDayNumber(month, day, year); // Calculates the date's position in the year or returns -1 if invalid.

                if (dayNumber == -1) { // Checks whether the entered date failed validation.
                    JOptionPane.showMessageDialog( // Opens a dialog to report the invalid date.
                        null, // Centers the message dialog on the screen.
                        "Invalid date!\nPlease enter a valid date." // Tells the user to provide a valid calendar date.
                    ); // Finishes showing the invalid-date message.
                } else { // Displays the date details when the date is valid.
                    JOptionPane.showMessageDialog( // Opens a dialog to show the calculated information.
                        null, // Centers the result dialog on the screen.
                        "Date: " + month + "/" + day + "/" + year // Adds the entered date to the result text.
                        + "\nDay Number: " + dayNumber // Adds the date's number within the year.
                        + "\nLeap Year: " + (isLeapYear(year) ? "Yes" : "No") // Adds whether the entered year is a leap year.
                    ); // Finishes displaying the date information.
                } // Ends the valid-date and invalid-date branches.

            } catch (NumberFormatException e) { // Handles input containing non-integer text.
                JOptionPane.showMessageDialog(null, "Please enter integers only."); // Tells the user that month, day, and year must be integers.
            } // Ends the invalid-number handler.
        } // Ends processing when OK was selected; Cancel skips the calculation.
    } // Ends the main method.

    public static int calculateDayNumber(int month, int day, int year) { // Returns the date's position in the year, or -1 when invalid.

        int[] daysInMonth = { // Stores the normal number of days in each month, in calendar order.
            31, 28, 31, 30, 31, 30, // Lists days from January through June.
            31, 31, 30, 31, 30, 31 // Lists days from July through December.
        }; // Finishes the month-length array.

        if (year < 1 || month < 1 || month > 12) { // Rejects years below one and months outside 1 through 12.
            return -1; // Signals that the provided date is invalid.
        } // Ends the year and month validation.

        if (isLeapYear(year)) { // Checks whether February has an extra day in this year.
            daysInMonth[1] = 29; // Changes February's length from 28 days to 29.
        } // Ends the leap-year adjustment.

        if (day < 1 || day > daysInMonth[month - 1]) { // Rejects days outside the selected month's valid range.
            return -1; // Signals that the provided date is invalid.
        } // Ends the day validation.

        int totalDays = 0; // Starts a running count of days before the entered date.

        for (int i = 0; i < month - 1; i++) { // Visits each month that comes before the entered month.
            totalDays += daysInMonth[i]; // Adds the full length of the current earlier month.
        } // Ends adding the days from earlier months.

        totalDays += day; // Adds the entered day to get its position in the year.

        return totalDays; // Returns the day number, from 1 to 365 or 366.
    } // Ends the day-number calculation method.

    public static boolean isLeapYear(int year) { // Returns whether the year follows the leap-year calendar rules.
        return (year % 4 == 0 && year % 100 != 0) // A year divisible by four is leap unless it is a century year.
                || (year % 400 == 0); // Century years are leap years when divisible by 400.
    } // Ends the leap-year check method.
} // Ends the DayNumberCalculator class.
