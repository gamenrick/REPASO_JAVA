package prog_poo1;

public class Pelicula extends Contenido implements Reproducible {

    private float presupuesto;

    public Pelicula(int id, String titulo, int duracion, String clasificacion, double presupuesto) {
        super(id, titulo, duracion, clasificacion);
        this.presupuesto = presupuesto;
    }

    @Override
    public float calcularCostoLicencia() {
        return presupuesto * 0.10f;
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo película: " + getTitulo());
    }
}
