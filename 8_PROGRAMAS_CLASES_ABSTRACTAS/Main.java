// Clase abstracta
abstract class Animal {
    protected String nombre;

    // Constructor
    public Animal(String nombre) {
        this.nombre = nombre;
    }

    // Método abstracto (debe implementarse en las subclases)
    public abstract void hacerSonido();

    // Método no abstracto (puede usarse tal cual o sobrescribirse)
    public void dormir() {
        System.out.println(nombre + " está durmiendo...");
    }
}

// Subclase concreta
class Perro extends Animal {
    public Perro(String nombre) {
        super(nombre);
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " dice: ¡Guau!");
    }
}

// Otra subclase concreta
class Gato extends Animal {
    public Gato(String nombre) {
        super(nombre);
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " dice: ¡Miau!");
    }
}

// Clase principal
public class Main {
    public static void main(String[] args) {
        // No se puede instanciar una clase abstracta directamente
        Animal perro = new Perro("Firulais");
        Animal gato = new Gato("Michi");

        perro.hacerSonido();
        perro.dormir();

        gato.hacerSonido();
        gato.dormir();
    }
}
