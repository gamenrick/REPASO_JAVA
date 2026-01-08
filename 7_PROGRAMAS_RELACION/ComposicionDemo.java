// Composición: un Coche siempre tiene un Motor que no puede existir sin él
class Motor {
    void arrancar() {
        System.out.println("Motor encendido");
    }
}

class Coche {
    private Motor motor;

    Coche() {
        motor = new Motor(); // Creación interna
    }

    void encender() {
        motor.arrancar();
        System.out.println("Coche en marcha");
    }
}

public class ComposicionDemo {
    public static void main(String[] args) {
        Coche coche = new Coche();
        coche.encender();
    }
}
