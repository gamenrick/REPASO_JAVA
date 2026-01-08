package prog_poo1;

public abstract class Contenido {
    protected int id, duracion;
    protected String titulo, clasificacion;

    public Contenido(int id, int duracion, String titulo, String clasificacion){
        this.id = id;
        this.duracion = duracion;
        this.titulo = titulo;
        this.clasificacion = clasificacion;
    }



    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public int getDuracion(){
        return duracion;
    }

    public void setDuracion(int duracion){
        this.duracion = duracion;
    }

    public String getTitulo(){
        return titulo;
    }

    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public String getClasificacion(){
        return clasificacion;
    }

    public void setClasificacion(String clasificacion){
        this.clasificacion = clasificacion;
    }






    public abstract float calcularCostoLicencia();

    public void mostrarInformacion(){
        System.out.println("Id: "+id);
        System.out.println("Titulo: " + titulo);
        System.out.println("Duracion: " + duracion);
        System.out.println("Clasificacion: " + clasificacion);
    }


    
}
