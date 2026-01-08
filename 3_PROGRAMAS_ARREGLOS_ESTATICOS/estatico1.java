public class estatico1 {
    public static void main(String[] args) {
        //rotacion eficiente de arreglo
        int[] arreglo = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;
        

        //tengo que rotar el arreglo k posiciones a la derecha

        for( int i = arreglo.length -1 ; i >= arreglo.length  - k ; i--){
            int espera = arreglo[arreglo.length -1];

            for(int j = arreglo.length -1; j >= 0 ; j--){
                if (j != 0) {
                    arreglo[j] = arreglo[j-1];
                    
                }else{
                    arreglo[0] = espera;
                    break;
                }
                

            }

        }
        for(int dato : arreglo){
            System.out.print(""+ dato + " ,");
        }
        

    }
    
}
