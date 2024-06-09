package calculator;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * A class to read postfix expressions from a file and evaluate them.
 */
public class ReadFromFile {

    private PostfixCalculator calculator;

    /**
     * Constructs a new ReadFromFile with the specified PostfixCalculator.
     *
     * @param calculator The PostfixCalculator object used to evaluate expressions.
     */
    public ReadFromFile(PostfixCalculator calculator) {
        this.calculator = calculator;
    }

    /**
     * Reads expressions from a text file, evaluates each expression, and prints the result.
     *
     * @param filename The name of the text file containing postfix expressions.
     */
    public void evaluateExpressionsFromFile(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            int lineNumber = 1;
            // Read each line from the file
            while ((line = reader.readLine()) != null) {
                try {
                    // Trim leading and trailing whitespace, then evaluate the expression
                    int result = calculator.evaluatePostfix(line.trim());
                    System.out.println("Result of expression " + lineNumber + ": " + result);
                } catch (InvalidPostfixExpressionException e) {
                    // Print an error message if an exception occurs during evaluation
                    System.err.println("Error in expression " + lineNumber + ": " + e.getMessage());
                }
                lineNumber++;
            }
        } catch (IOException e) {
            // Print an error message if there's an error reading the file
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
}
