public class Animal {
    private String nombre;
    private int edad;
    
    public Animal(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
    
    public void comer() {
        System.out.println(nombre + " está comiendo");
    }
    
    public void dormir() {
        System.out.println(nombre + " está durmiendo");
    }
    
    // Getters y setters
    public String getNombre() {
        return nombre;
    }
    
    public int getEdad() {
        return edad;
    }
}

public class Perro extends Animal {
    private String raza;
    
    public Perro(String nombre, int edad, String raza) {
        super(nombre, edad); // Llamada al constructor de la clase padre
        this.raza = raza;
    }
    
    public void ladrar() {
        System.out.println(getNombre() + " está ladrando");
    }
    
    public String getRaza() {
        return raza;
    }
}

public class Main {
    public static void main(String[] args) {
        Perro miPerro = new Perro("Firulais", 3, "Labrador");
        
        // Métodos heredados de Animal
        miPerro.comer();
        miPerro.dormir();
        
        // Método propio de Perro
        miPerro.ladrar();
        
        // Acceso a atributos mediante getters
        System.out.println("Nombre: " + miPerro.getNombre());
        System.out.println("Edad: " + miPerro.getEdad());
        System.out.println("Raza: " + miPerro.getRaza());
    }
}