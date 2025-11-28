package Model.DataContainers;

public class Point {
    public Integer index;
    public Double x;
    public Double y;
    public Double r;
    public boolean res;

    public Point(int index, double x, double y, double r, boolean res) {
        this.index = index;
        this.x = x;
        this.y = y;
        this.r = r;
        this.res = res;
    }

    public String getStrInd() {
        return Double.toString(index);
    }

    public String getStrX() {
        return Double.toString(x);
    }

    public String getStrY() {
        return Double.toString(y);
    }

    public String getStrR() {
        return Double.toString(r);
    }

    public String getStrRes() {
        return (res) ? "Попадание" : "Промах";
    }

    public Integer getIntInd() {
        return index;
    }

    public Double getDoubleX() {
        return x;
    }

    public Double getDoubleY() {
        return y;
    }

    public Double getDoubleR() {
        return r;
    }

    public Boolean getBoolRes() {
        return res;
    }
}
