public class ProductoFisico extends Producto {
    private double peso;

    public ProductoFisico(String nombre, double precio, double peso) {
        super(nombre, precio);
        this.peso = peso;
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("Producto Físico: " + getNombre() + " | Precio: Q" + getPrecio()
                + " | Peso: " + peso + " kg | Requiere envío.");
    }
}
