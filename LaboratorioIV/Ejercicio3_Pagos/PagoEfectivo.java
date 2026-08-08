public class PagoEfectivo extends Pago {
    private double montoRecibido;

    public PagoEfectivo(double monto, double montoRecibido) {
        super(monto);
        this.montoRecibido = montoRecibido;
    }

    @Override
    public void procesarPago() {
        double cambio = montoRecibido - getMonto();
        System.out.println("Procesando pago en efectivo por Q" + getMonto()
                + ". Cambio a entregar: Q" + cambio);
    }
}
