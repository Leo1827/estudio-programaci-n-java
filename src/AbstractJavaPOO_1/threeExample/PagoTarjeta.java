package AbstractJavaPOO_1.threeExample;

public class PagoTarjeta extends Pago{
    public PagoTarjeta(double monto){
        super(monto);
    }

    @Override
    public void procesarPago(){
        System.out.println("Procesando pago con tarjeta...");
        System.out.println("Pago aprobado con tarjeta");
    }


}
