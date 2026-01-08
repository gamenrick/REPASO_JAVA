package prog_poo1;

import java.util.ArrayList;
import java.util.List;

public class Usuario {

    private String nombre;
    private Suscripcion suscripcion;
    private List<Perfil> perfiles = new ArrayList<>();
    private List<Contenido> historial = new ArrayList<>();

    public Usuario(String nombre, Suscripcion suscripcion) {
        this.nombre = nombre;
        this.suscripcion = suscripcion;
    }

    // AGREGACIÓN
    public void agregarPerfil(Perfil perfil) {
        perfiles.add(perfil);
    }

    // ASOCIACIÓN
    public void verContenido(Contenido contenido) {
        historial.add(contenido);
        contenido.mostrarInformacion();
    }

    public void cambiarSuscripcion(Suscripcion nueva) {
        this.suscripcion = nueva;
    }
}
