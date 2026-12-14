package AbstractJavaPOO_1.threeExample;

public abstract class Pago {
    protected double monto;

    public Pago(double monto){
        this.monto = monto;
    }

    // Metodo abstracto
    public abstract void procesarPago();

    // Metodo concreto
    public void mostrarMonto(){
        System.out.println("Monto a pagar: $" + monto);
    }
}
