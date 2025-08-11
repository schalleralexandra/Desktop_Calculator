package calculator;

import javax.swing.*;

import java.awt.*;
import java.util.Map;

import static calculator.CalculatorConstants.*;

public class CalculatorController {
    private JLabel equationLabel;
    private JLabel resultLabel;
    private Map<String, JButton> buttonsMap;

    public CalculatorController(JLabel eqLabel, JLabel resLabel, Map<String, JButton> buttonsMap) {
        this.equationLabel = eqLabel;
        this.resultLabel = resLabel;
        this.buttonsMap = buttonsMap;

        bindActions();
    }

    private void bindActions() {
        buttonsMap.forEach((name, btn) ->
                btn.addActionListener(e -> handleButtonPress(name, btn.getText())));
    }

    private void handleButtonPress(String name, String text) {
        switch (name) {
            case "Clear" -> {
                equationLabel.setText("");
                resultLabel.setText("");
            }
            case "Delete" -> deleteLast();
            case "Equals" -> calculateResult();
            case "Parentheses" -> toggleParenthesis();
            case "SquareRoot" -> insertSquareRoot();
            case "PowerTwo" -> raiseToTwo();
            case "PowerY" -> raiseToY();
            case "ClearEntry" -> equationLabel.setText("");
            case "PlusMinus" -> togglePlusMinus();
            default -> appendToEquation(text);
        }
    }

    private void deleteLast(){
        String equation = equationLabel.getText().trim();
        if (!equation.isEmpty()) {
            equationLabel.setText(equation.substring(0, equation.length() - 1).trim());
        }
    }

    private void calculateResult() {
        String eq = equationLabel.getText().trim();
        equationLabel.setForeground(Color.BLACK);
        if (endsWithOperator(eq)){
            equationLabel.setForeground(Color.RED.darker());
            resultLabel.setText("0");
            return;
        }
        try{
            double result = ExpressionEvaluator.evaluate(eq);
            resultLabel.setText(result % 1 == 0 ?
                    String.valueOf((int)result) :
                    String.valueOf(result));
        } catch (Exception e) {
            equationLabel.setForeground(Color.RED.darker());
            resultLabel.setText("0");
        }
    }

    private void toggleParenthesis() {
        String eq = equationLabel.getText().trim();
        long openCount = eq.chars().filter(ch -> ch == '(').count();
        long closeCount = eq.chars().filter(ch -> ch == ')').count();
        boolean insertLeft = eq.isEmpty() ||
                openCount == closeCount ||
                OPERATOR_MAP.containsValue(String.valueOf(eq.charAt(eq.length() - 1))) ||
                eq.endsWith("(");
        equationLabel.setText( eq + (insertLeft ? "(" : ")" ));
    }

    private void insertSquareRoot() {
        String eq = equationLabel.getText().trim();
        equationLabel.setText(eq + " " + OPERATOR_MAP.get("sqrt") + " ( ");
    }

    private void raiseToTwo() {
        String eq = equationLabel.getText().trim();
        if (eq.isEmpty()) return;
        equationLabel.setText(eq + OPERATOR_MAP.get("^") + "(2) ");
    }

    private void raiseToY() {
        String eq = equationLabel.getText().trim();
        if (eq.isEmpty()) return;
        equationLabel.setText(eq + OPERATOR_MAP.get("^") + "("  );
    }

    private void togglePlusMinus() {
        String eq = equationLabel.getText().trim();

        // if empty -> insert "(-"
        if (eq.isEmpty()){
            equationLabel.setText("(-");
            return;
        }

        // toggle off if expression is fully wrapped in (-...)
        if (eq.startsWith("(-") && eq.endsWith(")")){
            String inner = eq.substring(2, eq.length() - 1);
            equationLabel.setText(inner.trim());
            return;
        }

        // if starts with (- only
        if (eq.startsWith("(-") && !eq.endsWith(")")){
            equationLabel.setText(eq.substring(2).trim());
            return;
        }

        // negate whole expression
        equationLabel.setText("(-(" + eq + "))");
    }


    private void appendToEquation(String text) {
        equationLabel.setText(equationLabel.getText() + text);
    }

    private boolean endsWithOperator(String eq) {
        if (eq.isEmpty()) return false;
        char lastChar = eq.trim().charAt(eq.trim().length() - 1);
        return OPERATOR_MAP.containsValue(String.valueOf(lastChar));
    }
}
