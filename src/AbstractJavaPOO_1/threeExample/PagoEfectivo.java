package AbstractJavaPOO_1.threeExample;

public class PagoEfectivo extends Pago{

    public PagoEfectivo(double monto){
        super(monto);
    }

    @Override
    public void procesarPago() {
        System.out.println("Procesando pago en efectivo...");
        System.out.println("pago recibido en efectivo.");
    }
}
