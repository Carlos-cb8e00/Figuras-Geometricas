package beans;

public class Rectangulo extends FiguraGeometrica{
    private double ladoMayor;
    private double ladoMenor;

    public double getLadoMenor() {
        return ladoMenor;
    }

    public void setLadoMenor(double ladoMenor) {
        this.ladoMenor = ladoMenor;
    }

    public double getLadoMayor() {
        return ladoMayor;
    }

    public void setLadoMayor(double ladoMayor) {
        this.ladoMayor = ladoMayor;
    }

    public double area(){
        return ladoMayor*ladoMenor;
    }
    public double perimetro(){
        return 2*(ladoMayor+ladoMenor);
    }
}
