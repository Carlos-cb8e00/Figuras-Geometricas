package beans;

public class Circulo extends FiguraGeometrica{
    private double radio;

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }

    public double area(){
        return Math.PI*radio*radio;
    }

    public double perimetro(){
        return 2*Math.PI*radio;
    }
}
