package calculator;

import javax.swing.*;
import java.awt.*;
import java.util.*;



public class Calculator extends JFrame {
    private final static int WIDTH = 320;
    private final static int HEIGHT = 470;

    private JLabel equationLabel;
    private JLabel resultLabel;

    private Map<String, JButton> buttonsMap = new HashMap<>();

    public Calculator() {
        super("Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(WIDTH, HEIGHT);
        setLayout(null);

        initLabels();
        JPanel buttonsPanel = initButtonsPannel();
        add(buttonsPanel);

        new CalculatorController(equationLabel, resultLabel, buttonsMap);

        setVisible(true);
    }

    private void initLabels() {
        equationLabel = new JLabel("", SwingConstants.RIGHT);
        equationLabel.setName("EquationLabel");
        equationLabel.setBounds(10,60,290,30);
        equationLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        add(equationLabel);

        resultLabel = new JLabel("", SwingConstants.RIGHT);
        resultLabel.setName("ResultLabel");
        resultLabel.setBounds(10,5, 290, 60);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 35));
        add(resultLabel);
    }

    private JPanel initButtonsPannel() {
        JPanel panel = new JPanel();
        panel.setBounds(10, 100, 290, 320);
        panel.setLayout(new GridLayout(6, 4, 5, 5));

        ButtonFactory.addAllButtons(panel, buttonsMap);
        return panel;
    }




}
