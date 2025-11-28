package Model;

public class Validator {
    public static boolean isValid(String x, String y, String r) {
        try {
            double numX = Double.parseDouble(x);
            double numY = Double.parseDouble(y);
            double numR = Double.parseDouble(r);
            return (numX <= 4) && (numX >= -4) && (numY >= -5) && (numY <= 3) && (numR >= 1) && (numR <= 5);
        } catch (NullPointerException | NumberFormatException e) {
            return false;
        }
    }
}
