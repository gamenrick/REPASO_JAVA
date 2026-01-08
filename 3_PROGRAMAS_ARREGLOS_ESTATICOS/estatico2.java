public class estatico2 {
    public static void main(String[] args) {
        //Segundo mayor SIN ordenar
        /*
        indentificar los dos valores mas altos sin que se repitan y sin ordenar el arreglo

         */

        int[] numeros = {15, 42, 7, 89, 23, 89, 56};

        int numMasMayor = 0;
        int numSegMayor = 0;

        for ( int numero  : numeros) {
            if (numero > numMasMayor) {
                numMasMayor = numero;

                

                
            }else if (numero > numSegMayor && numero != numMasMayor) {
                numSegMayor = numero;

            }

            
        }
        System.out.println("El primer numero mas alto es: " +numMasMayor + " seguido de: "+ numSegMayor);

        
    }
    
}
