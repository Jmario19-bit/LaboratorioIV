public class ProductoDigital extends Producto {
    private double tamanoMB;

    public ProductoDigital(String nombre, double precio, double tamanoMB) {
        super(nombre, precio);
        this.tamanoMB = tamanoMB;
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("Producto Digital: " + getNombre() + " | Precio: Q" + getPrecio()
                + " | Tamaño: " + tamanoMB + " MB | Descarga inmediata.");
    }
}
