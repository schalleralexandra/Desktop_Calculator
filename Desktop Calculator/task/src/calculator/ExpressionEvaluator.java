package calculator;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

import static calculator.CalculatorConstants.*;

public class ExpressionEvaluator {
    public static double evaluate(String expr) throws Exception {
        List<String> tokens = tokenizeExpression(expr);
        List<String> postfix = convertToPostfix(tokens);
        return evaluatePostfix(postfix);
    }

    /**
     * Splits a mathematical expression into tokens, separating numbers and operators.
     * This method handles multi-digit numbers and decimal points, ensuring that
     * each number is treated as a single token.
     *
     * @param expr the mathematical expression as a string.
     * @return a list of strings where each string is a token (number or operator).
     */
    private static List<String> tokenizeExpression(String expr){
        List<String> tokens = new ArrayList<>();
        StringBuilder num = new StringBuilder();

        for (char ch : expr.toCharArray()) {
            if(Character.isDigit(ch) || ch == '.') {
                num.append(ch);
            } else if (ch == ' ') {
                addTokenIfExists(num, tokens);
            } else if (OPERATOR_MAP.containsValue(String.valueOf(ch)) ||
                    ch == '(' || ch == ')' || ch == '\u221A') {
                addTokenIfExists(num, tokens);
                tokens.add(String.valueOf(ch));
            }
        }
        addTokenIfExists(num, tokens);
        return tokens;
    }

    private static void addTokenIfExists(StringBuilder num, List<String> tokens) {
        if (!num.isEmpty()) {
            tokens.add(num.toString());
            num.setLength(0);
        }
    }

    /**
     * Converts an infix expression (as a list of tokens) to postfix (Reverse Polish) notation.
     * Handles operator precedence (e.g., × and ÷ before + and −) and left-to-right associativity.
     *
     * @param tokens List of tokens representing an infix expression (e.g., ["3", "+", "4", "×", "2"])
     * @return       List of tokens in postfix order (e.g., ["3", "4", "2", "×", "+"])
     */
    private static List<String> convertToPostfix(List<String> tokens) {
        //output list for postfix tokens
        List<String> output = new ArrayList<>();
        // stack for operators
        Stack<String> stack = new Stack<>();


        for (String token : tokens) {
            // if token is a number, add it to output
            if (token.matches("\\d+(\\.\\d+)?")){
                output.add(token);
            }
            // if token is an operator,
            // while there is an operator at the top of the stack
            // with a higher or equal precedence, pop it from the stack
            // and add it to the output list
            else if (PRECEDENCE.containsKey(token)) {
                processOperators(token, stack, output);
                stack.push(token);
            }
            // if token is a left parenthesis, push it to the stack
            else if (token.equals("(")) {
                stack.push(token);
            }
            // if token is a right parenthesis
            // pop operators until left parenthesis is found
            else if (token.equals(")")) {
                processParentheses(stack, output);
            }
        }
        // while stack is not empty, pop operators from stack and add to output list
        while (!stack.isEmpty()) {
            output.add(stack.pop());
        }
        return output;
    }

    /**
     * Processes operators in the stack based on precedence rules and adds them to the output list.
     * Ensures that operators with higher or equal precedence at the top of the stack
     * are moved to the output before the current operator is pushed onto the stack.
     *
     * @param token the current operator being processed.
     * @param stack the stack holding operators temporarily during conversion.
     * @param output the list to which operators are added in the correct order.
     */
    private static void processOperators(String token, Stack<String> stack, List<String> output) {
        while (!stack.isEmpty() &&
                PRECEDENCE.containsKey(stack.peek()) &&
                PRECEDENCE.get(stack.peek()) >= PRECEDENCE.get(token)) {
            output.add(stack.pop());
        }
    }

    /**
     * Processes closing parentheses in a mathematical expression during the conversion
     * from infix to postfix notation. Pops and moves elements from the stack to the output
     * until an opening parenthesis is encountered, indicating the end of a parenthesized expression.
     * The opening parenthesis is then removed from the stack.
     *
     * @param stack the stack holding operators and parentheses during the conversion process.
     * @param output the list collecting the postfix expression tokens.
     */
    private static void processParentheses(Stack<String> stack, List<String> output) {
        while (!stack.isEmpty() && !stack.peek().equals("(")) {
            output.add(stack.pop());
        }
        if (!stack.isEmpty() && stack.peek().equals("(")) {
            stack.pop();
        }
    }

    /**
     * Evaluates a postfix (Reverse Polish Notation) expression.
     *
     * Example:
     *   Postfix: ["3", "4", "2", "×", "+"]   // equivalent to infix: 3 + (4 × 2)
     *   Process:
     *      push 3
     *      push 4
     *      push 2
     *      pop 2 and 4 → multiply → push 8
     *      pop 8 and 3 → add      → push 11
     *   Result = 11
     *
     * @param postfix List of tokens in postfix order (produced by infixToPostfix)
     * @return        The calculated result as a double
     * @throws Exception if an invalid operator is found or a divide-by-zero occurs
     */
    private static double evaluatePostfix(List<String> postfix) throws Exception {
        // stack to hold intermediate results
        Stack<Double> stack = new Stack<>();

        // loop through each token in postfix
        for (String token : postfix){
            // if token is a number, push it to the stack
            if (token.matches("\\d+(\\.\\d+)?")){
                stack.push(Double.valueOf(token));
            }
            // if token is an operator, pop in reverse order of operation
            else if (PRECEDENCE.containsKey(token)) {
                // square root operator
                if (token.equals("\u221A")) {
                    double a = stack.pop();
                    if (a < 0){
                        throw new Exception("Cannot take square root of a negative number.");
                    }
                    stack.push(Math.sqrt(a));
                } else {
                    double b = stack.pop();
                    double a = stack.pop();

                    // perform the operation based on the operator
                    switch (token) {
                        case "\u002B" -> stack.push(a + b);
                        case "\u2212" -> stack.push(a - b);
                        case "\u00D7" -> stack.push(a * b);
                        case "\u00F7" -> {
                            if (b == 0) {
                                throw new Exception("Cannot divide by zero.");
                            }
                            stack.push(a / b);
                        }
                        case "^" -> stack.push(Math.pow(a, b));
                    }
                }

            }
        }
        return stack.pop();
    }
}
