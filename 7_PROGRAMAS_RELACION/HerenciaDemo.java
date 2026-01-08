// Herencia: Perro hereda de Animal
class Animal {
    void comer() {
        System.out.println("El animal come");
    }
}

class Perro extends Animal {
    void ladrar() {
        System.out.println("El perro ladra");
    }
}

public class HerenciaDemo {
    public static void main(String[] args) {
        Perro p = new Perro();
        p.comer(); // Método heredado
        p.ladrar(); // Método propio
    }
}
