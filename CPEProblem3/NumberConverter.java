package CPEProblem3; // Set this class package.
import javax.swing.JOptionPane; // Import a library feature.

public class NumberConverter { // Declare the program class.
    public static void main(String[] args) { // Program starts here.

        String decimalInput = JOptionPane.showInputDialog("Enter a positive decimal value:"); // Ask the user for input.
        int decimal = Integer.parseInt(decimalInput); // Convert text to an integer.


        String options = "value to which number system:\n1 – Decimal to Binary\n2 – Decimal to Octal\n3 – Decimal to Hexadecimal"; // Store text for input or output.
        String choiceInput = JOptionPane.showInputDialog(options); // Ask the user for input.
        int choice = Integer.parseInt(choiceInput); // Convert text to an integer.

        String result = ""; // Store text for input or output.

        switch (choice) { // Start this code block.
            case 1: // Handle this selected choice.
                int[] binary = new int[32]; // Create an array for stored values.
                int index = 0; // Store a value for the calculation.
                int temp = decimal; // Store a value for the calculation.

                if (temp == 0) { // Start this code block.
                    binary[index++] = 0; // Increase the counter by one.
                } else { // Start this code block.
                    while (temp > 0) { // Start this code block.
                        binary[index++] = temp % 2; // Increase the counter by one.
                        temp /= 2; // Set or update this value.
                    } // Close this code block.
                } // Close this code block.


                StringBuilder binaryStr = new StringBuilder(); // Create text to build the result.
                for (int i = index - 1; i >= 0; i--) { // Start this code block.
                    binaryStr.append(binary[i]); // Perform this program step.
                } // Close this code block.
                result = "Equivalent of " + decimal + " in binary is " + binaryStr.toString(); // Set or update this value.
                break; // Exit this loop or selection.

            case 2:  // Handle this selected choice.
                int[] octal = new int[32]; // Create an array for stored values.
                index = 0; // Set or update this value.
                temp = decimal; // Set or update this value.

                if (temp == 0) { // Start this code block.
                    octal[index++] = 0; // Increase the counter by one.
                } else { // Start this code block.
                    while (temp > 0) { // Start this code block.
                        octal[index++] = temp % 8; // Increase the counter by one.
                        temp /= 8; // Set or update this value.
                    } // Close this code block.
                } // Close this code block.


                StringBuilder octalStr = new StringBuilder(); // Create text to build the result.
                for (int i = index - 1; i >= 0; i--) { // Start this code block.
                    octalStr.append(octal[i]); // Perform this program step.
                } // Close this code block.
                result = "Equivalent of " + decimal + " in octal is " + octalStr.toString(); // Set or update this value.
                break; // Exit this loop or selection.

            case 3:  // Handle this selected choice.
                char[] hex = new char[32]; // Create an array for stored values.
                index = 0; // Set or update this value.
                temp = decimal; // Set or update this value.

                if (temp == 0) { // Start this code block.
                    hex[index++] = '0'; // Increase the counter by one.
                } else { // Start this code block.
                    while (temp > 0) { // Start this code block.
                        int remainder = temp % 16; // Store a value for the calculation.
                        if (remainder < 10) { // Start this code block.
                            hex[index++] = (char)(remainder + '0'); // Increase the counter by one.
                        } else { // Start this code block.
                            hex[index++] = (char)(remainder - 10 + 'A'); // Increase the counter by one.
                        } // Close this code block.
                        temp /= 16; // Set or update this value.
                    } // Close this code block.
                } // Close this code block.


                StringBuilder hexStr = new StringBuilder(); // Create text to build the result.
                for (int i = index - 1; i >= 0; i--) { // Start this code block.
                    hexStr.append(hex[i]); // Perform this program step.
                } // Close this code block.
                result = "Equivalent of " + decimal + " in hexadecimal is " + hexStr.toString(); // Set or update this value.
                break; // Exit this loop or selection.

            default: // Handle any other choice.
                result = "Invalid choice"; // Set or update this value.
        } // Close this code block.

        JOptionPane.showMessageDialog(null, result); // Show information to the user.
    } // Close this code block.
} // Close this code block.
