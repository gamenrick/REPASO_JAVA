// Superclase
class Animal {
    public void hacerSonido() {
        System.out.println("El animal hace un sonido.");
    }
}

// Subclase 1
class Perro extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("El perro ladra.");
    }
}

// Subclase 2
class Gato extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("El gato maúlla.");
    }
}

public class Main {
    public static void main(String[] args) {
        Animal animal1 = new Perro(); // Polimorfismo
        Animal animal2 = new Gato();  // Polimorfismo

        animal1.hacerSonido(); // Llama al método de la clase Perro
        animal2.hacerSonido(); // Llama al método de la clase Gato
    }
}