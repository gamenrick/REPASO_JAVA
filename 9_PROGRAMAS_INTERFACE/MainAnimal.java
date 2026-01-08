// Definición de la interfaz
interface Animal {
    void hacerSonido(); // Método abstracto
    void dormir();      // Otro método abstracto
}

// Clase que implementa la interfaz
class Perro implements Animal {
    @Override
    public void hacerSonido() {
        System.out.println("El perro ladra: ¡Guau!");
    }

    @Override
    public void dormir() {
        System.out.println("El perro está durmiendo...");
    }
}

// Clase principal para probar
public class MainAnimal {
    public static void main(String[] args) {
        Animal miPerro = new Perro(); // Polimorfismo
        miPerro.hacerSonido();
        miPerro.dormir();
    }
}
