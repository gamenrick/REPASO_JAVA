package prog_poo1;

import java.util.ArrayList;
import java.util.List;

public class Serie extends Contenido implements Reproducible {

    private List<Episodio> episodios = new ArrayList<>();

    public Serie(int id, String titulo, String clasificacion) {
        super(id, titulo, 0, clasificacion);
    }

    // COMPOSICIÓN
    public void agregarEpisodio(Episodio episodio) {
        episodios.add(episodio);
    }

    @Override
    public float calcularCostoLicencia() {
        return episodios.size() * 500;
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo serie: " + getTitulo());
    }
}
