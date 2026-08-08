public class Main {
    public static void main(String[] args) {
        Vehiculo[] vehiculos = new Vehiculo[2];
        vehiculos[0] = new Carro("Toyota", "Corolla", 2022, 4);
        vehiculos[1] = new Moto("Yamaha", "FZ", 2023, 150);

        System.out.println("=== Sistema de Vehículos ===");
        for (Vehiculo v : vehiculos) {
            // Polimorfismo: mismo método, comportamiento distinto según la subclase
            v.mostrarDatos();
        }
    }
}
