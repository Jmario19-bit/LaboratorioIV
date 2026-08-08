public class Main {
    public static void main(String[] args) {
        Animal[] animales = new Animal[2];
        animales[0] = new Perro("Rex");
        animales[1] = new Gato("Michi");

        System.out.println("=== Sistema de Animales ===");
        for (Animal animal : animales) {
            // Polimorfismo: se invoca hacerSonido() sin saber la clase concreta
            animal.hacerSonido();
        }
    }
}
