package calculator;

import javax.swing.*;

import java.util.Map;

import static calculator.CalculatorConstants.*;

public class ButtonFactory {
    public static void addAllButtons(JPanel panel, Map<String, JButton> buttonsMap) {
        addButton(panel, "()", "Parentheses", buttonsMap);
        addButton(panel, "CE", "ClearEntry", buttonsMap);
        addButton(panel, "C", "Clear", buttonsMap);
        addButton(panel, "Del", "Delete", buttonsMap);

        addButton(panel, "x²", "PowerTwo", buttonsMap);
        addButton(panel, "<html>x<sup>y</sup></html>", "PowerY", buttonsMap);
        addButton(panel, OPERATOR_MAP.get("sqrt"), "SquareRoot", buttonsMap);
        addButton(panel, OPERATOR_MAP.get("/"), "Divide", buttonsMap);

        for (int i = 7; i <= 9; i++) addButton(panel, String.valueOf(i), getNumberName(i), buttonsMap);
        addButton(panel, OPERATOR_MAP.get("*"), "Multiply", buttonsMap);

        for (int i = 4; i <= 6; i++) addButton(panel, String.valueOf(i), getNumberName(i), buttonsMap);
        addButton(panel, OPERATOR_MAP.get("-"), "Subtract", buttonsMap);

        for (int i = 1; i <= 3; i++) addButton(panel, String.valueOf(i), getNumberName(i), buttonsMap);
        addButton(panel, OPERATOR_MAP.get("+"), "Add", buttonsMap);

        addButton(panel, OPERATOR_MAP.get("+-"), "PlusMinus", buttonsMap);
        addButton(panel, "0", "Zero", buttonsMap);
        addButton(panel, ".", "Dot", buttonsMap);
        addButton(panel, "=", "Equals", buttonsMap);

    }

    private static void addButton(JPanel panel, String text, String name, Map<String, JButton> buttonsMap) {
        JButton btn = new JButton(text);
        btn.setName(name);
        buttonsMap.put(name, btn);
        panel.add(btn);
    }

    private static String getNumberName(int num) {
        switch (num) {
            case 1: return "One";
            case 2: return "Two";
            case 3: return "Three";
            case 4: return "Four";
            case 5: return "Five";
            case 6: return "Six";
            case 7: return "Seven";
            case 8: return "Eight";
            case 9: return "Nine";
            default: return "";
        }
    }
}
