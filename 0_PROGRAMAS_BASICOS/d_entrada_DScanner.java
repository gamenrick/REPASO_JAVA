import java.util.*;

public class d_entrada_DScanner {
    public static void main(String[] args) {
        Random ran = new Random();
        Scanner lee = new Scanner(System.in);

        
        System.out.println("Ingresa el limite inferior de tu numero: ");
        int num1 = lee.nextInt();
        System.out.println("INgresa el limite superior de tu numero aleatorio: ");
        int num2 = lee.nextInt();
        int numAleatorio = ran.nextInt(num1,num2);
        System.out.println("El numero aleatorio es: "+numAleatorio);
    }
    
}
