package CPEProblem3; // Places this class in the CPEProblem3 package.
import javax.swing.JOptionPane; // Provides popup dialogs for entering values and showing results.

public class NumberConverter { // Defines the program that converts decimal integers to other number systems.
    public static void main(String[] args) { // Java begins running the program in this method.

        String decimalInput = JOptionPane.showInputDialog("Enter a positive decimal value:"); // Prompts the user for the decimal number to convert.
        int decimal = Integer.parseInt(decimalInput); // Converts the entered text into an integer.

        String options = "value to which number system:\n1 – Decimal to Binary\n2 – Decimal to Octal\n3 – Decimal to Hexadecimal"; // Lists the three available conversion choices.
        String choiceInput = JOptionPane.showInputDialog(options); // Displays the choices and reads the user's selection.
        int choice = Integer.parseInt(choiceInput); // Converts the selected option into an integer.

        String result = ""; // Creates a place to store the conversion result or an error message.

        switch (choice) { // Selects the conversion method based on the user's choice.
            case 1: // Runs the decimal-to-binary conversion.
                int[] binary = new int[32]; // Creates an array to store binary digits in reverse order.
                int index = 0; // Tracks the next free position in the digits array.
                int temp = decimal; // Copies the input so repeated division does not change the original value.

                if (temp == 0) { // Handles zero because the division loop would otherwise not run.
                    binary[index++] = 0; // Stores zero as the only binary digit.
                } else { // Converts positive values by repeated division.
                    while (temp > 0) { // Continues until all binary digits have been found.
                        binary[index++] = temp % 2; // Stores the remainder, which is the next binary digit.
                        temp /= 2; // Divides by two to process the next binary place.
                    } // Ends the repeated division for binary conversion.
                } // Ends the special handling for zero.

                StringBuilder binaryStr = new StringBuilder(); // Creates text to assemble the binary digits.
                for (int i = index - 1; i >= 0; i--) { // Reads the stored remainders backward to get the correct digit order.
                    binaryStr.append(binary[i]); // Adds the current binary digit to the result text.
                } // Ends assembling the binary digits.
                result = "Equivalent of " + decimal + " in binary is " + binaryStr.toString(); // Builds the final binary conversion message.
                break; // Stops this switch branch so another conversion is not run.

            case 2: // Runs the decimal-to-octal conversion.
                int[] octal = new int[32]; // Creates an array to store octal digits in reverse order.
                index = 0; // Resets the array position for the octal digits.
                temp = decimal; // Copies the original value for repeated division by eight.

                if (temp == 0) { // Handles zero because the division loop would otherwise not run.
                    octal[index++] = 0; // Stores zero as the only octal digit.
                } else { // Converts positive values by repeated division.
                    while (temp > 0) { // Continues until all octal digits have been found.
                        octal[index++] = temp % 8; // Stores the remainder, which is the next octal digit.
                        temp /= 8; // Divides by eight to process the next octal place.
                    } // Ends the repeated division for octal conversion.
                } // Ends the special handling for zero.

                StringBuilder octalStr = new StringBuilder(); // Creates text to assemble the octal digits.
                for (int i = index - 1; i >= 0; i--) { // Reads the stored remainders backward to get the correct digit order.
                    octalStr.append(octal[i]); // Adds the current octal digit to the result text.
                } // Ends assembling the octal digits.
                result = "Equivalent of " + decimal + " in octal is " + octalStr.toString(); // Builds the final octal conversion message.
                break; // Stops this switch branch so another conversion is not run.

            case 3: // Runs the decimal-to-hexadecimal conversion.
                char[] hex = new char[32]; // Creates an array for hexadecimal digits, including letters A through F.
                index = 0; // Resets the array position for the hexadecimal digits.
                temp = decimal; // Copies the original value for repeated division by sixteen.

                if (temp == 0) { // Handles zero because the division loop would otherwise not run.
                    hex[index++] = '0'; // Stores zero as the only hexadecimal digit.
                } else { // Converts positive values by repeated division.
                    while (temp > 0) { // Continues until all hexadecimal digits have been found.
                        int remainder = temp % 16; // Finds the next hexadecimal digit as a remainder from zero to fifteen.
                        if (remainder < 10) { // Checks whether the digit is represented by 0 through 9.
                            hex[index++] = (char)(remainder + '0'); // Converts a remainder from zero to nine into its character.
                        } else { // Handles digit values ten through fifteen.
                            hex[index++] = (char)(remainder - 10 + 'A'); // Converts remainders ten through fifteen into A through F.
                        } // Ends the choice between numeric and letter hexadecimal digits.
                        temp /= 16; // Divides by sixteen to process the next hexadecimal place.
                    } // Ends the repeated division for hexadecimal conversion.
                } // Ends the special handling for zero.

                StringBuilder hexStr = new StringBuilder(); // Creates text to assemble the hexadecimal digits.
                for (int i = index - 1; i >= 0; i--) { // Reads the stored remainders backward to get the correct digit order.
                    hexStr.append(hex[i]); // Adds the current hexadecimal digit to the result text.
                } // Ends assembling the hexadecimal digits.
                result = "Equivalent of " + decimal + " in hexadecimal is " + hexStr.toString(); // Builds the final hexadecimal conversion message.
                break; // Stops this switch branch after completing the conversion.

            default: // Runs when the user enters a choice other than 1, 2, or 3.
                result = "Invalid choice"; // Sets an error message for an unsupported option.
        } // Ends the selection among the conversion options.

        JOptionPane.showMessageDialog(null, result); // Displays the conversion answer or invalid-choice message.
    } // Ends the main method.
} // Ends the NumberConverter class.
