package calculator;

import java.util.Map;

public class CalculatorConstants {

    public static final Map<String, String> OPERATOR_MAP = Map.of(
            "+", "\u002B",
            "-", "\u2212",
            "*", "\u00D7",
            "/", "\u00F7",
            "sqrt", "\u221A",
            "+-", "\u00B1",
            "^", "^"
    );

    public static final Map<String, Integer> PRECEDENCE = Map.of(
            "\u002B", 1,  // +
            "\u2212", 1,  // −
            "\u00D7", 2,  // ×
            "\u00F7", 2,  // ÷
            "\u221A", 3,  // √
            "^", 4
    );
}
