// Asociación: un Profesor enseña a un Estudiante
class Estudiante {
    String nombre;
    Estudiante(String nombre) { this.nombre = nombre; }
}

class Profesor {
    String nombre;
    Profesor(String nombre) { this.nombre = nombre; }

    void ensenar(Estudiante e) {
        System.out.println(nombre + " enseña a " + e.nombre);
    }
}

public class AsociacionDemo {
    public static void main(String[] args) {
        Profesor prof = new Profesor("Ana");
        Estudiante est = new Estudiante("Luis");
        prof.ensenar(est);
    }
}
