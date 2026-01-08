package prog_poo1;

public class Suscripcion {

    private String tipo;
    private double costoMensual;

    public Suscripcion(String tipo, double costoMensual) {
        this.tipo = tipo;
        this.costoMensual = costoMensual;
    }

    public String getTipo() {
        return tipo;
    }
}
