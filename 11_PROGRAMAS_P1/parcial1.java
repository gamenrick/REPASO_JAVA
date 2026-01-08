import java.util.Scanner;

public class parcial1 {
    public static void main(String[] args) {
        ejercicios ej = new ejercicios();
        ej.ejercicio4();
        
    }
    
}
class ejercicios{
    Scanner lee = new Scanner(System.in);
    public void ejercicio1(){
        //Ejercicio 1
        /*
        Dado un numero entero N introducido por el usuario, 
        si N es par imprimir el numero elevado a la potencia, si es impar 
        imprimir todos los numeros en el intervalo [0: 2N]

         */
        try {
            System.out.println("Ingresa un numero entero: ");
            int numero = lee.nextInt();
            if (numero % 2 == 0) {
                //el numero es par
                System.out.println("El numero par a la sexta potencia es: " + Math.pow(numero, 6));
                
            }else{
                System.out.println("El numero es impar: ");
                for(int i = 0 ; i <= numero ; i += 2 ){
                    System.out.println(""+ i + " ,");
                }

            }


            
        } catch (Exception e) {
            System.out.println("El valor que ingresaste es incorrecto, intentalo de nuevo");
            ejercicio1();
        }
        



    }

    public void ejercicio2(){
        /*
        Dado un numero binario, calcular su equivalente en base 10 e imprimirlo
         */
        System.out.println("Ingresa un numero binario (solo 0 y 1");
        String binario = lee.nextLine();
        int tamano = binario.length();
        System.out.println("El tamano del binario es: " + tamano);
        int valor10 = 0;
        int exp = 0;

        for (int i = tamano -1 ; i >= 0 ; i --) {
            if(binario.charAt(i) == '1'){

                int op = (int) Math.pow(2, exp);
                valor10 += op;
                exp++;

                

            }else if(binario.charAt(i) == '0'){
                //no se hace nada pero se mantiene para corroborar que esta bien
                //se actualiza el contador
                exp++;

            }else{
                System.out.println("Este dato no es correcto");
                break;
            }
            
        }
        System.out.println("El valor en base 10 es: " + valor10);
    }

    public void ejercicio3(){
        //dibuja un rectangulo de tamaño N * M DADOS POR EL USUARIO impreso con cualquier caracter
        System.out.println("Ingresa lo alto N de un rectangulo: "  );
        int N = lee.nextInt();
        System.out.println("Ingresa lo ancho M de un rectangulo: ");
        int M = lee.nextInt();

        for (int i = 0 ; i < N ; i ++) {
            System.out.println("");


            for(int j = 0 ; j < M ; j ++){
                System.out.print("#");

            }
            
        }
        System.out.println("");
    }

    public void ejercicio4(){
        try {
            System.out.println("Ingresa las horas: ");
            int horas = lee.nextInt();
            System.out.println("Ingresa los minutos: " );
            int minutos = lee.nextInt();
            int op = minutos + 70;
            while (op > 60) { 
                horas ++;
                op -=60;
            }
            System.out.println("La hora sumados 70 min es: " + horas + " : " + op);

            
        } catch (Exception e) {
            System.out.println("Valores incorrectos, intentalo de nuevo");
            ejercicio4();
        }

        
        


    }

    public void ejercicio5(){
        

            
    }
}
