package AbstractJavaPOO_1.twoExample;

public class Cuadrado extends Figura{

    private double lado;

    public Cuadrado(double x, double y, double lado) {
        super(x, y);
        this.lado = lado;
    }

    public Cuadrado() {

    }

    @Override
    public double calcularArea() {
        double resultado = lado * lado;
        return resultado;
    }
}
