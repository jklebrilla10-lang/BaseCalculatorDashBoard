package Prompt;
public class BaseConverter {

    public boolean validateInput(String value, int base) {
        if (value == null || value.trim().isEmpty()) return false;
        String v = value.trim().toUpperCase();
        for (char c : v.toCharArray()) {
            int digit = Character.digit(c, base);
            if (digit == -1) return false;
        }
        return true;
    }

    public long convertToDecimal(String value, int base) {
        return Long.parseLong(value.trim().toUpperCase(), base);
    }

    public String convertFromDecimal(long value, int base) {
        return Long.toString(value, base).toUpperCase();
    }

    public String performArithmetic(String n1, String n2, int b1, int b2, String op) {
        long val1 = convertToDecimal(n1, b1);
        long val2 = convertToDecimal(n2, b2);
        long result;
        switch (op) {
            case "+": result = val1 + val2; break;
            case "-": result = val1 - val2; break;
            case "*": result = val1 * val2; break;
            case "/":
                if (val2 == 0) throw new ArithmeticException("Division by zero");
                result = val1 / val2;
                break;
            default: throw new IllegalArgumentException("Unknown operator: " + op);
        }
        return String.valueOf(result);
    }

    public String[] getAllBases(long decimal) {
        return new String[]{
            convertFromDecimal(decimal, 2),
            convertFromDecimal(decimal, 8),
            String.valueOf(decimal),
            convertFromDecimal(decimal, 16)
        };
    }
}