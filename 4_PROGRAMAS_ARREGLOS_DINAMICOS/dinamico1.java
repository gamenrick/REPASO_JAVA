import java.util.*;
public class dinamico1 {
    public static void main(String[] args) {

        ArrayList<Integer> numeros = new ArrayList<>(
        Arrays.asList(4, 5, 4, 2, 5, 1, 2, 3, 3, 1));


        ArrayList<Integer> corregida = new ArrayList<>();

        for (int i = 0 ; i < numeros.size() ; i++) {
            int primerNum = numeros.get(i);

            for (int j = i +1 ; j < numeros.size() ; j++) {
                int segNum = numeros.get(j);

                if (primerNum == segNum) {

                    numeros.remove(j);
                    i --;
                    
                }
                
            }

            
        }
        System.out.println("Lista actual : " + numeros.toString());


    }
    
}
