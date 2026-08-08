public class Main {
    public static void main(String[] args) {
        try {
            Empleado[] empleados = new Empleado[2];
            empleados[0] = new EmpleadoTiempoCompleto("Ana López", 6500.00);
            empleados[1] = new EmpleadoPorHoras("Carlos Pérez", 80, 45.50);

            System.out.println("=== Sistema de Empleados ===");
            for (Empleado e : empleados) {
                // Polimorfismo: cada tipo de empleado calcula su pago de forma distinta
                System.out.println(e.getNombre() + " -> Pago: Q" + e.calcularPago());
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error en los datos del empleado: " + e.getMessage());
        }
    }
}
