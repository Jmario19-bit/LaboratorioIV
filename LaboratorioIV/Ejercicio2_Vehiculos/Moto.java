public class Moto extends Vehiculo {
    private int cilindrada;

    public Moto(String marca, String modelo, int anio, int cilindrada) {
        super(marca, modelo, anio);
        this.cilindrada = cilindrada;
    }

    @Override
    public void mostrarDatos() {
        System.out.println("Moto -> Marca: " + getMarca() + ", Modelo: " + getModelo()
                + ", Año: " + getAnio() + ", Cilindrada: " + cilindrada + "cc");
    }
}
