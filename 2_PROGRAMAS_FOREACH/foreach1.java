
public class foreach1 {
    public static void main(String[] args) {
        int[] calificaciones = {85, 90, 78, 92, 88, 70};

        int sumatoria = 0;
        int numAprobados = 0;
        int calMasAlta = 0;
        int contador = 0;


        for(int calificacion : calificaciones){
            System.out.println(""+ calificacion + ", ");

            sumatoria += calificacion;

            if(calificacion >= 70){
                numAprobados ++;
            }
            if( calificacion >= calMasAlta){
                calMasAlta = calificacion;
            }
            contador ++;
        }
        float promedio = sumatoria / contador;
        System.out.println("El promedio de las calificaciones es: " + promedio);
        System.out.println("NUmero de calificaciones aprobatorias: "+ numAprobados);
        System.out.println("La calificacion mas alta es: "+calMasAlta);

    }    
}
