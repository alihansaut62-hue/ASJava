package klass;

public class rectangle extends shape{

    public rectangle(double a, double b){
        super(a, b);

    }

    public rectangle(double size){
        this(size ,size);

    }



    @Override
    public double Perimeter() {
        return getA() + getB() * 2;
    }
}
