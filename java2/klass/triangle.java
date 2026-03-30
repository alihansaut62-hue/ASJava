package klass;

public class triangle extends shape {
    private double c;

    public triangle(double c, double a, double b) {
        super(a, b);
        this.c = c;
    }


    @Override
    public double Perimeter() {
        return getA() + getB() + c;
    }
}

