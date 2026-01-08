package prog_poo1;

public class Main {

    public static void main(String[] args) {

        // Suscripciones
        Suscripcion basica = new Suscripcion("Básica", 99);
        Suscripcion premium = new Suscripcion("Premium", 199);

        // Usuario
        Usuario usuario = new Usuario("Enrique", basica);
        usuario.agregarPerfil(new Perfil("Principal"));
        usuario.agregarPerfil(new Perfil("Niños"));

        // Contenidos
        Pelicula pelicula = new Pelicula(1, "Inception", 148, "PG-13", 160000000);
        Serie serie = new Serie(2, "Breaking Bad", "TV-MA");

        serie.agregarEpisodio(new Episodio("Piloto", 58));
        serie.agregarEpisodio(new Episodio("Cat's in the Bag", 48));

        // Reproductor
        Reproductor reproductor = new Reproductor();

        // Asociación usuario-contenido
        usuario.verContenido(pelicula);
        usuario.verContenido(serie);

        // Reproducción
        reproductor.reproducirContenido(pelicula);
        reproductor.reproducirContenido(serie);

        // Polimorfismo
        System.out.println("Costo licencia película: $" + pelicula.calcularCostoLicencia());
        System.out.println("Costo licencia serie: $" + serie.calcularCostoLicencia());

        // Cambio de suscripción
        usuario.cambiarSuscripcion(premium);
        System.out.println("Suscripción actualizada correctamente");
    }
}
