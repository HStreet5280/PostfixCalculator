package calculator;

/**
 * Main class to demonstrate the functionality of the PostfixCalculator.
 */
public class Main {

    public static void main(String[] args) {
        PostfixCalculator calculator = new PostfixCalculator();
        ReadFromFile fileEvaluator = new ReadFromFile(calculator);

        // Evaluate expressions from the text file
        fileEvaluator.evaluateExpressionsFromFile("C:\\Users\\stree\\eclipse-workspace\\csc400Mod4\\PostfixExpressions.txt");
    }
}
