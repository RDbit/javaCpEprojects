
// Identifies the package this class belongs to.
package CPEProblem6;

// Makes a library class available to this program.
import javax.swing.*;
// Makes a library class available to this program.
import java.awt.GridLayout;

// Declares the program class.
public class DayNumberCalculator {

    // Defines the main method where program execution begins.
    public static void main(String[] args) {

        // Stores or updates a value used in the program.
        JTextField monthField = new JTextField();
        // Stores or updates a value used in the program.
        JTextField dayField = new JTextField();
        // Stores or updates a value used in the program.
        JTextField yearField = new JTextField();

        // Stores or updates a value used in the program.
        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));

        // Executes this operation in the current program step.
        panel.add(new JLabel("Enter month (1-12):"));
        // Executes this operation in the current program step.
        panel.add(monthField);

        // Executes this operation in the current program step.
        panel.add(new JLabel("Enter day:"));
        // Executes this operation in the current program step.
        panel.add(dayField);

        // Executes this operation in the current program step.
        panel.add(new JLabel("Enter year:"));
        // Executes this operation in the current program step.
        panel.add(yearField);

        // Shows the input panel and records confirm or cancel.
        int result = JOptionPane.showConfirmDialog(
            // Continues the current expression or declaration.
            null,
            // Continues the current expression or declaration.
            panel,
            // Continues the current expression or declaration.
            "Day Number Calculator",
            // Continues the current expression or declaration.
            JOptionPane.OK_CANCEL_OPTION
        // Executes this operation in the current program step.
        );

        // Starts a code block for a class, method, condition, loop, or selection.
        if (result == JOptionPane.OK_OPTION) {

            // Starts a code block for a class, method, condition, loop, or selection.
            try {
                // Converts text input into a whole number.
                int month = Integer.parseInt(monthField.getText());
                // Converts text input into a whole number.
                int day = Integer.parseInt(dayField.getText());
                // Converts text input into a whole number.
                int year = Integer.parseInt(yearField.getText());

                // Declares a variable that stores a value used by the program.
                int dayNumber = calculateDayNumber(month, day, year);

                // Starts a code block for a class, method, condition, loop, or selection.
                if (dayNumber == -1) {
                    // Displays information or a result to the user.
                    JOptionPane.showMessageDialog(
                        // Continues the current expression or declaration.
                        null,
                        // Continues the current expression or declaration.
                        "Invalid date!\nPlease enter a valid date."
                    // Executes this operation in the current program step.
                    );
                // Starts a code block for a class, method, condition, loop, or selection.
                } else {
                    // Displays information or a result to the user.
                    JOptionPane.showMessageDialog(
                        // Continues the current expression or declaration.
                        null,
                        // Continues the current expression or declaration.
                        "Date: " + month + "/" + day + "/" + year
                        // Continues the current expression or declaration.
                        + "\nDay Number: " + dayNumber
                        // Continues the current expression or declaration.
                        + "\nLeap Year: " + (isLeapYear(year) ? "Yes" : "No")
                    // Executes this operation in the current program step.
                    );
                // Closes the current code block.
                }

            // Starts a code block for a class, method, condition, loop, or selection.
            } catch (NumberFormatException e) {
                // Displays information or a result to the user.
                JOptionPane.showMessageDialog(null, "Please enter integers only.");
            // Closes the current code block.
            }
        // Closes the current code block.
        }
    // Closes the current code block.
    }

    // Defines a reusable method that calculates and returns an integer.
    public static int calculateDayNumber(int month, int day, int year) {

        // Starts a code block for a class, method, condition, loop, or selection.
        int[] daysInMonth = {
            // Continues the current expression or declaration.
            31, 28, 31, 30, 31, 30,
            // Continues the current expression or declaration.
            31, 31, 30, 31, 30, 31
        // Closes the current code block.
        };

        // Starts a code block for a class, method, condition, loop, or selection.
        if (year < 1 || month < 1 || month > 12) {
            // Returns a result to the code that called this method.
            return -1;
        // Closes the current code block.
        }

        // Starts a code block for a class, method, condition, loop, or selection.
        if (isLeapYear(year)) {
            // Stores or updates a value used in the program.
            daysInMonth[1] = 29;
        // Closes the current code block.
        }

        // Starts a code block for a class, method, condition, loop, or selection.
        if (day < 1 || day > daysInMonth[month - 1]) {
            // Returns a result to the code that called this method.
            return -1;
        // Closes the current code block.
        }

        // Declares a variable that stores a value used by the program.
        int totalDays = 0;

        // Starts a code block for a class, method, condition, loop, or selection.
        for (int i = 0; i < month - 1; i++) {
            // Stores or updates a value used in the program.
            totalDays += daysInMonth[i];
        // Closes the current code block.
        }

        // Stores or updates a value used in the program.
        totalDays += day;

        // Returns a result to the code that called this method.
        return totalDays;
    // Closes the current code block.
    }

    // Defines a reusable method that returns true or false.
    public static boolean isLeapYear(int year) {
        // Returns a result to the code that called this method.
        return (year % 4 == 0 && year % 100 != 0)
                // Stores or updates a value used in the program.
                || (year % 400 == 0);
    // Closes the current code block.
    }
// Closes the current code block.
}
