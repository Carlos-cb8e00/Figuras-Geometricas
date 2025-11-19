import beans.Circulo;
import beans.Cuadrado;
import beans.FiguraGeometrica;
import beans.Triangulo;

import java.util.ArrayList;

public class CalculoFiguras {
    public static class Rectangulo {
        FiguraGeometrica figura;
       ArrayList<FiguraGeometrica> figuras = new ArrayList<>();
       Circulo circulo = new Circulo();
       Triangulo triangulo = new Triangulo();
       Rectangulo rectangulo = new Rectangulo();
       Cuadrado cuadrado = new Cuadrado();

        figuras.add(circulo);
    }
}
