import java.util.Scanner;

public class EntradaNumerica {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Ingrese un número: ");
            int numero = Integer.parseInt(sc.nextLine());
            System.out.println("Número ingresado correctamente: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Error: el valor ingresado no es un número válido (se ingresó texto).");
        } finally {
            sc.close();
        }
    }
}
