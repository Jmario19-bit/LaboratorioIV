public class Carro extends Vehiculo {
    private int cantidadPuertas;

    public Carro(String marca, String modelo, int anio, int cantidadPuertas) {
        super(marca, modelo, anio);
        this.cantidadPuertas = cantidadPuertas;
    }

    @Override
    public void mostrarDatos() {
        System.out.println("Carro -> Marca: " + getMarca() + ", Modelo: " + getModelo()
                + ", Año: " + getAnio() + ", Puertas: " + cantidadPuertas);
    }
}
