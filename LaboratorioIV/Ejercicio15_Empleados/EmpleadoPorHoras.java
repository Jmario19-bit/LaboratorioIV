public class EmpleadoPorHoras extends Empleado {
    private double horasTrabajadas;
    private double pagoPorHora;

    public EmpleadoPorHoras(String nombre, double horasTrabajadas, double pagoPorHora) {
        super(nombre);
        if (horasTrabajadas < 0 || pagoPorHora < 0) {
            throw new IllegalArgumentException("Las horas trabajadas y el pago por hora no pueden ser negativos.");
        }
        this.horasTrabajadas = horasTrabajadas;
        this.pagoPorHora = pagoPorHora;
    }

    @Override
    public double calcularPago() {
        return horasTrabajadas * pagoPorHora;
    }
}
