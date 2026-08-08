import java.util.Scanner;

public class DivisionSegura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Ingrese el primer número (dividendo): ");
            double numero1 = Double.parseDouble(sc.nextLine());

            System.out.print("Ingrese el segundo número (divisor): ");
            double numero2 = Double.parseDouble(sc.nextLine());

            double resultado = dividir(numero1, numero2);
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error: debe ingresar valores numéricos válidos.");
        } finally {
            sc.close();
        }
    }

    public static double dividir(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("No se puede dividir entre cero.");
        }
        return a / b;
    }
}
