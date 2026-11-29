// Identifies the package this class belongs to.
package CPEProblem3;
// Makes a library class available to this program.
import javax.swing.JOptionPane;

// Declares the program class.
public class NumberConverter {
    // Defines the main method where program execution begins.
    public static void main(String[] args) {
       
        // Opens a dialog to collect text from the user.
        String decimalInput = JOptionPane.showInputDialog("Enter a positive decimal value:");
        // Converts text input into a whole number.
        int decimal = Integer.parseInt(decimalInput);
        
       
        // Declares text used for input, choices, or output.
        String options = "value to which number system:\n1 – Decimal to Binary\n2 – Decimal to Octal\n3 – Decimal to Hexadecimal";
        // Opens a dialog to collect text from the user.
        String choiceInput = JOptionPane.showInputDialog(options);
        // Converts text input into a whole number.
        int choice = Integer.parseInt(choiceInput);
        
        // Declares text used for input, choices, or output.
        String result = "";
        
        // Starts a code block for a class, method, condition, loop, or selection.
        switch (choice) {
            // Starts the branch for this selected option.
            case 1:
                // Creates an array for storing values used in the calculation.
                int[] binary = new int[32];
                // Declares a variable that stores a value used by the program.
                int index = 0;
                // Declares a variable that stores a value used by the program.
                int temp = decimal;
                
                // Starts a code block for a class, method, condition, loop, or selection.
                if (temp == 0) {
                    // Increases a counter or total by one.
                    binary[index++] = 0;
                // Starts a code block for a class, method, condition, loop, or selection.
                } else {
                    // Starts a code block for a class, method, condition, loop, or selection.
                    while (temp > 0) {
                        // Increases a counter or total by one.
                        binary[index++] = temp % 2;
                        // Stores or updates a value used in the program.
                        temp /= 2;
                    // Closes the current code block.
                    }
                // Closes the current code block.
                }
                
                
                // Creates a text builder for assembling output.
                StringBuilder binaryStr = new StringBuilder();
                // Starts a code block for a class, method, condition, loop, or selection.
                for (int i = index - 1; i >= 0; i--) {
                    // Executes this operation in the current program step.
                    binaryStr.append(binary[i]);
                // Closes the current code block.
                }
                // Stores or updates a value used in the program.
                result = "Equivalent of " + decimal + " in binary is " + binaryStr.toString();
                // Exits the current loop or selection branch.
                break;
                
            // Starts the branch for this selected option.
            case 2: 
                // Creates an array for storing values used in the calculation.
                int[] octal = new int[32];
                // Stores or updates a value used in the program.
                index = 0;
                // Stores or updates a value used in the program.
                temp = decimal;
                
                // Starts a code block for a class, method, condition, loop, or selection.
                if (temp == 0) {
                    // Increases a counter or total by one.
                    octal[index++] = 0;
                // Starts a code block for a class, method, condition, loop, or selection.
                } else {
                    // Starts a code block for a class, method, condition, loop, or selection.
                    while (temp > 0) {
                        // Increases a counter or total by one.
                        octal[index++] = temp % 8;
                        // Stores or updates a value used in the program.
                        temp /= 8;
                    // Closes the current code block.
                    }
                // Closes the current code block.
                }
                
                
                // Creates a text builder for assembling output.
                StringBuilder octalStr = new StringBuilder();
                // Starts a code block for a class, method, condition, loop, or selection.
                for (int i = index - 1; i >= 0; i--) {
                    // Executes this operation in the current program step.
                    octalStr.append(octal[i]);
                // Closes the current code block.
                }
                // Stores or updates a value used in the program.
                result = "Equivalent of " + decimal + " in octal is " + octalStr.toString();
                // Exits the current loop or selection branch.
                break;
                
            // Starts the branch for this selected option.
            case 3: 
                // Creates an array for storing values used in the calculation.
                char[] hex = new char[32];
                // Stores or updates a value used in the program.
                index = 0;
                // Stores or updates a value used in the program.
                temp = decimal;
                
                // Starts a code block for a class, method, condition, loop, or selection.
                if (temp == 0) {
                    // Increases a counter or total by one.
                    hex[index++] = '0';
                // Starts a code block for a class, method, condition, loop, or selection.
                } else {
                    // Starts a code block for a class, method, condition, loop, or selection.
                    while (temp > 0) {
                        // Declares a variable that stores a value used by the program.
                        int remainder = temp % 16;
                        // Starts a code block for a class, method, condition, loop, or selection.
                        if (remainder < 10) {
                            // Increases a counter or total by one.
                            hex[index++] = (char)(remainder + '0');
                        // Starts a code block for a class, method, condition, loop, or selection.
                        } else {
                            // Increases a counter or total by one.
                            hex[index++] = (char)(remainder - 10 + 'A');
                        // Closes the current code block.
                        }
                        // Stores or updates a value used in the program.
                        temp /= 16;
                    // Closes the current code block.
                    }
                // Closes the current code block.
                }
                
                
                // Creates a text builder for assembling output.
                StringBuilder hexStr = new StringBuilder();
                // Starts a code block for a class, method, condition, loop, or selection.
                for (int i = index - 1; i >= 0; i--) {
                    // Executes this operation in the current program step.
                    hexStr.append(hex[i]);
                // Closes the current code block.
                }
                // Stores or updates a value used in the program.
                result = "Equivalent of " + decimal + " in hexadecimal is " + hexStr.toString();
                // Exits the current loop or selection branch.
                break;
                
            // Provides the fallback when no listed option matches.
            default:
                // Stores or updates a value used in the program.
                result = "Invalid choice";
        // Closes the current code block.
        }
        
        // Displays information or a result to the user.
        JOptionPane.showMessageDialog(null, result);
    // Closes the current code block.
    }
// Closes the current code block.
}
