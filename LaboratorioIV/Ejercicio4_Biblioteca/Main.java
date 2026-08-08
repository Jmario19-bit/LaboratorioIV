public class Main {
    public static void main(String[] args) {
        Material[] materiales = new Material[2];
        materiales[0] = new Libro("Clean Code", "Robert C. Martin", 464);
        materiales[1] = new Revista("National Geographic", "Varios autores", 245);

        System.out.println("=== Sistema de Biblioteca ===");
        for (Material m : materiales) {
            m.mostrarInformacion();
        }
    }
}
