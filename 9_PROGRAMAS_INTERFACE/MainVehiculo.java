interface Vehiculo {
    int VELOCIDAD_MAXIMA = 120; // Constante (public static final implícito)

    void arrancar();

    // Método con implementación por defecto
    default void mostrarVelocidadMaxima() {
        System.out.println("Velocidad máxima: " + VELOCIDAD_MAXIMA + " km/h");
    }
}

class Coche implements Vehiculo {
    @Override
    public void arrancar() {
        System.out.println("El coche ha arrancado.");
    }
}

public class MainVehiculo {
    public static void main(String[] args) {
        Coche miCoche = new Coche();
        miCoche.arrancar();
        miCoche.mostrarVelocidadMaxima();
    }
}
