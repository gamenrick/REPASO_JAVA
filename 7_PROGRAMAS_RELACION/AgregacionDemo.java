import java.util.ArrayList;
import java.util.List;

// Agregación: un Departamento tiene Empleados, pero estos pueden existir sin el Departamento
class Empleado {
    String nombre;
    Empleado(String nombre) { this.nombre = nombre; }
}

class Departamento {
    String nombre;
    List<Empleado> empleados = new ArrayList<>();

    Departamento(String nombre) { this.nombre = nombre; }

    void agregarEmpleado(Empleado e) {
        empleados.add(e);
    }
}

public class AgregacionDemo {
    public static void main(String[] args) {
        Empleado e1 = new Empleado("Carlos");
        Empleado e2 = new Empleado("María");

        Departamento dep = new Departamento("Recursos Humanos");
        dep.agregarEmpleado(e1);
        dep.agregarEmpleado(e2);

        System.out.println(dep.nombre + " tiene " + dep.empleados.size() + " empleados.");
    }
}
