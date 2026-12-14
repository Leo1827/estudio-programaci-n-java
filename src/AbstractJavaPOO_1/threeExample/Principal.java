package AbstractJavaPOO_1.threeExample;

public class Principal {
    public static void main(String[] args){
        Pago pago = new PagoTarjeta(150000);
        Pago pago2 = new PagoEfectivo(80000);

        System.out.println("======= Pago con tarjeta =======");

        pago.mostrarMonto();
        pago.procesarPago();

        System.out.println();
        System.out.println("========= Pago en efectivo ========");

        pago2.procesarPago();
        pago2.mostrarMonto();
    }
}
