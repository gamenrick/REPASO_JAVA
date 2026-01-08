
import java.util.ArrayList;


public class foreach2 {
    public static void main(String[] args) {


        ArrayList<String> estudiantes = new ArrayList<>();
        estudiantes.add("Ana");
        estudiantes.add("Luis");
        estudiantes.add("María");
        estudiantes.add("Carlos");
        estudiantes.add("Sofía");

        ArrayList<String> nomVocales = new ArrayList<>();
        int cont5Letras = 0;


        for(String estudiante : estudiantes){
            System.out.println(""+estudiante.toUpperCase());
            if( estudiante.charAt(0) == 'A' || estudiante.charAt(0) == 'E' || estudiante.charAt(0) == 'I' || estudiante.charAt(0) == 'O' || estudiante.charAt(0) == 'U'){
                nomVocales.add(estudiante);
            }
            if(estudiante.length() > 5){
                cont5Letras ++;

            }
        }
        System.out.println(""+ cont5Letras + " personas tienen un nombre de mas de 5 letras" );
        System.out.println("Estos son los nombres que empiezan con vocal: " +  nomVocales);
        
    }
}
