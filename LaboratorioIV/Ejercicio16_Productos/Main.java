public class Main {
    public static void main(String[] args) {
        Producto[] productos = new Producto[2];
        productos[0] = new ProductoFisico("Teclado mecánico", 350.00, 1.2);
        productos[1] = new ProductoDigital("Curso de Java", 199.99, 850);

        System.out.println("=== Sistema de Productos ===");
        for (Producto p : productos) {
            p.mostrarDetalle();
        }
    }
}
