package beans;

public class Triangulo extends FiguraGeometrica{
    private double base;
    private double altura;

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double area() {
        return (base*altura)/2;
    }

    public double perimetro() {
        return base + Math.sqrt((base/2)*(base/2)+(altura/2)*(altura/2))*2;
    }
}
