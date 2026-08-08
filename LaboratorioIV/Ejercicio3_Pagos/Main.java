public class Main {
    public static void main(String[] args) {
        Pago[] pagos = new Pago[2];
        pagos[0] = new PagoTarjeta(150.50, "4111222233334444");
        pagos[1] = new PagoEfectivo(80.00, 100.00);

        System.out.println("=== Sistema de Pagos ===");
        for (Pago p : pagos) {
            p.procesarPago();
        }
    }
}
