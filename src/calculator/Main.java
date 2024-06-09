package calculator;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Main class to demonstrate the functionality of the PostfixCalculator.
 */
public class Main {

    public static void main(String[] args) {
        PostfixCalculator calculator = new PostfixCalculator();

        // Evaluate expressions from the text file
        evaluateExpressionsFromFile("C:\\Users\\stree\\eclipse-workspace\\csc400Mod4\\PostfixExpressions.txt", calculator);
    }

    /**
     * Reads expressions from a text file, evaluates each expression, and prints the result.
     *
     * @param filename   The name of the text file containing postfix expressions.
     * @param calculator The PostfixCalculator object used to evaluate expressions.
     */
    public static void evaluateExpressionsFromFile(String filename, PostfixCalculator calculator) {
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
