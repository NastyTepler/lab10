package app;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class CalculatorController {
    @FXML
    private TextField display;

    private double num1 = 0;
    private String operator = "";
    private boolean startNewNumber = true;

    @FXML
    public void initialize() {
        display.setText("0");
    }

    @FXML
    private void handleDigit(ActionEvent event) {
        String digit = ((Button) event.getSource()).getText();

        if (startNewNumber) {
            display.setText(digit);
            startNewNumber = false;
        } else {
            if (display.getText().equals("0")) {
                display.setText(digit);
            } else {
                display.setText(display.getText() + digit);
            }
        }
    }

    @FXML
    private void handleOperator(ActionEvent event) {
        String newOperator = ((Button) event.getSource()).getText();

        if (!startNewNumber) {
            calculate();
        }

        if (operator.isEmpty() || startNewNumber) {
            num1 = Double.parseDouble(display.getText());
        }

        operator = newOperator;
        startNewNumber = true;
    }

    @FXML
    private void handleEquals() {
        calculate();
        startNewNumber = true;
    }

    @FXML
    private void handleClear() {
        display.setText("0");
        num1 = 0;
        operator = "";
        startNewNumber = true;
    }

    private void calculate() {
        if (operator.isEmpty()) return;

        double num2 = Double.parseDouble(display.getText());

        try {
            switch (operator) {
                case "+" -> display.setText(String.valueOf(num1 + num2));
                case "-" -> display.setText(String.valueOf(num1 - num2));
                case "*" -> display.setText(String.valueOf(num1 * num2));
                case "/" -> {
                    if (num2 == 0) throw new ArithmeticException("Деление на ноль!");
                    display.setText(String.valueOf(num1 / num2));
                }
            }
            num1 = Double.parseDouble(display.getText());
        } catch (ArithmeticException e) {
            display.setText("Error");
            num1 = 0;
            operator = "";
            startNewNumber = true;
        }
    }
}