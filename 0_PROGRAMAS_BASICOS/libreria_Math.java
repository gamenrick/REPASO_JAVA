


public class libreria_Math {
    public static void main(String[] args) {

            //NOTA: PARA OCUPAR LA LIBRERIA Math no se instancia nada.



            double exponente = Math.pow(3, 2); //3 al cuadrado
            System.out.println("exponente a la potencia N: "+ exponente);

            double raizCuadrada = Math.sqrt(10);
            System.out.println("Raiz cuadrada de 10:"+ raizCuadrada);

            //para redondear

            Math.round(3.6);   // 4
            Math.floor(3.9);   // 3.0
            Math.ceil(3.1);    // 4.0

            //para valor absoluto, maximo y minimo
            Math.abs(-5);      // 5
            Math.max(10, 20);  // 20
            Math.min(10, 20);  // 10

            //constantes
            double pii = Math.PI;
            double euler = Math.E;

            //trigonometria en radiales
            Math.sin(Math.PI / 2); // 1.0
            Math.cos(0);           // 1.0
            Math.tan(Math.PI / 4); // 1.0

            //GENERAR un rango especifico
            //este metodo genera un flotante, por ello se multiplica y se convierte en entero
            int n = (int)(Math.random() * 10) + 1; // 1 a 10

            









    }
    
}
