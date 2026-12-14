package AbstractJavaPOO_1.twoExample;

public abstract class Circulo extends Figura{
    private double radio;

    public Circulo(double x, double y, double radio) {
        super(x, y);
        this.radio = radio;
    }

    public Circulo() {

    }

    @Override
    public double calcularArea(){
        double pi = 3.14;
        double resultado = pi * radio * radio;
        return resultado;
    }
}
