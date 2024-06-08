package calculator;

import java.util.Stack;

public class PostfixCalculator {

    // Method to evaluate a postfix expression
    public int evaluatePostfix(String postfixExpression) throws InvalidPostfixExpressionException {
        // Create a stack to hold operands
        Stack<Integer> stack = new Stack<>();

        try {
            // Split the postfix expression into tokens based on spaces
            String[] tokens = postfixExpression.split(" ");

            // Process each token
            for (String token : tokens) {
                // Check if the token is a number
                if (isNumber(token)) {
                    // Push the number onto the stack
                    stack.push(Integer.parseInt(token));
                } else {
                    // Token is an operator; pop two operands from the stack
                    if (stack.size() < 2) {
                        throw new InvalidPostfixExpressionException("Error: Invalid postfix expression");
                    }
                    int operand2 = stack.pop(); // Second operand
                    int operand1 = stack.pop(); // First operand

                    // Perform the operation and push the result back onto the stack
                    switch (token) {
                        case "+":
                            stack.push(operand1 + operand2);
                            break;
                        case "-":
                            stack.push(operand1 - operand2);
                            break;
                        case "*":
                            stack.push(operand1 * operand2);
                            break;
                        case "/":
                            stack.push(operand1 / operand2);
                            break;
                        case "%":
                            stack.push(operand1 % operand2);
                            break;
                        default:
                            throw new InvalidPostfixExpressionException("Error: Invalid operator " + token);
                    }
                }
            }

            // The result should be the only element left on the stack
            if (stack.size() != 1) {
                throw new InvalidPostfixExpressionException("Error: Invalid postfix expression");
            }
            return stack.pop();
        } catch (Exception e) {
            throw new InvalidPostfixExpressionException("Error: Invalid postfix expression");
        }
    }

    // Helper method to check if a token is a number
    private boolean isNumber(String token) {
        try {
            Integer.parseInt(token);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
