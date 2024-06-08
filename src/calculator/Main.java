package calculator;

public class Main {

    public static void main(String[] args) {
        PostfixCalculator calculator = new PostfixCalculator();

        // Example 1: Valid Expression
        String expression1 = "5 3 2 * +"; // Infix Representation: 5 + (3 * 2)
        try {
            System.out.println("Result 1: " + calculator.evaluatePostfix(expression1)); // Output should be 11
        } catch (InvalidPostfixExpressionException e) {
            System.err.println(e.getMessage());
        }

        // Example 2: Valid Expression
        String expression2 = "8 4 2 / -"; // Infix Representation: 8 - (4 / 2)
        try {
            System.out.println("Result 2: " + calculator.evaluatePostfix(expression2)); // Output should be 6
        } catch (InvalidPostfixExpressionException e) {
            System.err.println(e.getMessage());
        }

        // Example 3: Valid Expression
        String expression3 = "9 3 * 2 7 / +"; // Infix Representation: (9 * 3) + (2 / 7)
        try {
            System.out.println("Result 3: " + calculator.evaluatePostfix(expression3)); // Output should be 27
        } catch (InvalidPostfixExpressionException e) {
            System.err.println(e.getMessage());
        }

        // Example 4: Invalid Expression
        String expression4 = "6 3 + 4"; // Missing operand
        try {
            System.out.println("Result 4: " + calculator.evaluatePostfix(expression4)); // Should print an error message
        } catch (InvalidPostfixExpressionException e) {
            System.err.println(e.getMessage());
        }
    }
}
