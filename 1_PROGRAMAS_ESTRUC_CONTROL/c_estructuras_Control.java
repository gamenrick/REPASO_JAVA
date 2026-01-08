import java.util.*;

public class c_estructuras_Control {
    public static void main(String[] args) {

        Scanner lee = new Scanner(System.in);
        operaciones_Seleccionadas op = new operaciones_Seleccionadas();

        int decision = 0;

        while(decision != 10){ 

            System.out.println("Escoge una de las siguientes opciones:");
            System.out.println("1: validador de edad y categoria");
            System.out.println("2: tabla de multiplicar interactiva");
            System.out.println("3: suma de numeros hasta que el usuario diga que basta");
            System.out.println("4: menu de operaciones matematicas");
            System.out.println("5: contador con reglas especiales");
            System.out.println("6:escogiste el caso 6: simulacion de acceso con intentos limitados");
            System.out.println("10: para salir del menu");
            decision = lee.nextInt();





            switch (decision) {
                case 1:
                    System.out.println("escogiste el caso 1: validador de edad y categoria");
                    op.caso1();
                    break;

                case 2:
                    System.out.println("escogiste el caso 2: tabla de multiplicar interactiva");
                    op.caso2();
                    break;

                case 3:
                    System.out.println("escogiste el caso 3: suma de numeros hasta que el usuario diga que basta");
                    op.caso3();
                    break;

                case 4:
                    System.out.println("escogiste el caso 4: menu de operaciones matematicas");
                    break;

                case 5:
                    System.out.println("escogiste el caso 5: contador con reglas especiales");
                    break;

                case 6:
                    System.out.println("escogiste el caso 6: simulacion de acceso con intentos limitados");
                    break;

                case 10:
                    System.out.println("adios");
                    break;


                default:
                    System.out.println("tu decision no coincide con ninguna de las opciones, intentalo de nuevo");
            }
        }

    }

    
}

class operaciones_Seleccionadas{
    Scanner lee = new Scanner(System.in);

    public void caso1(){
        System.out.println("Ingresa tu edad");
        int edad = lee.nextInt();

        if(edad >= 0 && edad <12){
            System.out.println("Eres un niño");
        }else if(edad >= 12 && edad <=17){
            System.out.println("Eres un adolecente");

        }else if(edad >=18 && edad <=64){
            System.out.println("Eres un adulto");
        }else if (edad >= 65 && edad <=120) {
            System.out.println("eres un adulto mayor");
            
        }else{
            System.out.println("tu edad es invalida");
        }
    }

    public void caso2(){
        System.out.println("INgresa el numero del cual quieres saber su tabla de multiplicar hasta x10:");
        int num = lee.nextInt();
        for( int i = 1; i <=10; i++){
            int op = num * i;
            System.out.println(""+num + " x "+ i+ " = "+ op);
        }
    }

    public void caso3(){
        int valorAgregado = -1;
        int valorTotal = 0;
        int contador = 0;

        while(valorAgregado != 0){
            System.out.println("Agrega otro valor:");
            valorAgregado = lee.nextInt();
            valorTotal += valorAgregado;
            if(valorAgregado !=0){
                contador ++;

            }
        }
        System.out.println("llevas acumulado: "+valorTotal);
        System.out.println("INgresaste "+ contador + " numeros en total");


    }

    public void caso4(){
        
    }

    public void caso5(){

    }

    public void caso6(){
        
    }

}
