package Model;

public class HitHandler {
     public static boolean inArea(double x, double y, double r) {
        if (x >= 0 && y >= 0) {
            return false;
        } else if (x >= 0 && y < 0) {
            return y >= x / 2 - r / 2;
        } else if (x < 0 && y >= 0) {
            return (-x <= r / 2) && (y <= r);
        } else if (x < 0 && y < 0) {
            return (x * x + y * y <= r * r);
        }
        return false;
    }
}
