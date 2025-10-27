# PostfixCalculator

A Java program that reads postfix expressions from a text file, evaluates them, and prints the results. The program supports basic arithmetic operations (`+`, `-`, `*`, `/`, `%`) and includes error handling for invalid expressions.

## Features

- Evaluates postfix expressions
- Reads expressions from a text file
- Handles invalid expressions gracefully
- Supports addition, subtraction, multiplication, division, and modulus

## Files

- `Main.java` – Launches the program and reads the file
- `PostfixCalculator.java` – Handles postfix evaluation
- `ReadFromFile.java` – Reads expressions from a text file
- `InvalidPostfixExpressionException.java` – Custom exception for invalid expressions

## Usage

1. Place your postfix expressions in a text file (one expression per line).
2. Update the file path in `Main.java` to point to your file:

```java
fileEvaluator.evaluateExpressionsFromFile("C:\\path\\to\\PostfixExpressions.txt");
