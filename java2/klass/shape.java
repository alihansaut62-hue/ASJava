package klass;

public abstract class shape {
    protected double a;
    protected double b;

    public shape(double a, double b) {
        this.a = a;
        this.b = b;}

    public shape(double size) {
        this(size, size);}

    public final double getA() {
        return a;
    }

    public final double getB() {
        return b;
    }

    public void setB(double b) {
        this.b = b;
    }

    public void setA(double a) {
        this.a = a;
    }

    public shape() {
        this.a = 2;
        this.b = 2;
        System.err.println("a=" + a + " b=" + b);}



    public abstract double Perimeter();

















}
