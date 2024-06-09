package calculator;

/**
 * An exception thrown when an invalid postfix expression is encountered.
 */
public class InvalidPostfixExpressionException extends Exception {

    /**
     * Constructs a new InvalidPostfixExpressionException with the specified detail message.
     *
     * @param message The detail message.
     */
    public InvalidPostfixExpressionException(String message) {
        super(message);
    }
}
