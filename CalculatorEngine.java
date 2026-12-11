public class CalculatorEngine {
    private double num1 = 0;
    private String operator = "";
    private boolean startNewNumber = true;

    public String inputDigit(String currentDisplay, String digit) {
        if (currentDisplay.equals("Error")) {
            startNewNumber = false;
            return digit;
        }
        if (startNewNumber || currentDisplay.equals("0")) {
            startNewNumber = false;
            return digit;
        }
        return currentDisplay + digit;
    }

    public String inputDecimal(String currentDisplay) {
        if (currentDisplay.equals("Error") || startNewNumber) {
            startNewNumber = false;
            return "0.";
        }
        if (!currentDisplay.contains(".")) {
            return currentDisplay + ".";
        }
        return currentDisplay;
    }

    public String clear() {
        num1 = 0;
        operator = "";
        startNewNumber = true;
        return "0";
    }

    public String delete(String currentDisplay) {
        if (currentDisplay.equals("Error")) {
            return clear();
        }
        if (currentDisplay.length() > 1 && !startNewNumber) {
            return currentDisplay.substring(0, currentDisplay.length() - 1);
        }
        startNewNumber = true;
        return "0";
    }

    public String setOperator(String currentDisplay, String newOperator) {
        if (currentDisplay.equals("Error")) {
            currentDisplay = "0";
        }
        String result = currentDisplay;
        if (!operator.isEmpty() && !startNewNumber) {
            result = calculate(currentDisplay);
            if (result.equals("Error")) {
                return result;
            }
        }
        num1 = Double.parseDouble(result);
        operator = newOperator;
        startNewNumber = true;
        return result;
    }

    public String calculate(String currentDisplay) {
        if (operator.isEmpty() || currentDisplay.equals("Error")) {
            return currentDisplay;
        }

        double num2 = Double.parseDouble(currentDisplay);
        double result = 0;

        switch (operator) {
            case "+":
                result = num1 + num2;
                break;
            case "-":
                result = num1 - num2;
                break;
            case "*":
                result = num1 * num2;
                break;
            case "/":
                if (num2 == 0) {
                    operator = "";
                    startNewNumber = true;
                    return "Error";
                }
                result = num1 / num2;
                break;
        }

        operator = "";
        startNewNumber = true;
        return formatResult(result);
    }

    private String formatResult(double value) {
        // معالجة دقة الفاصلة العائمة مثل 0.1 + 0.2 = 0.30000000000000004
        value = Math.round(value * 1e10) / 1e10;
        if (value == (long) value) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }
}
