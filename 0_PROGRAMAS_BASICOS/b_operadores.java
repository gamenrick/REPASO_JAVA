public class b_operadores {
    public static void main(String[] args) {
        //OPERADOR DE ASIGNACION
        //se utiliza '=' para asignar a un espacio de memoria un dato

        //OPERADORES ARITMETICOS

        int suma = 5 + 5;
        int suma2 = 15 + 10;
        float resta = 10 - 4.4f;
        double multiplicacion = 124324321 * 234.342;
        float division = 5/10000;
        float modulo = 1000%5;

        boolean a = true;
        boolean b = false;

        //OPERADORES LOGICOS

        // AND lógico (&&)
        System.out.println("a && b = " + (a && b)); // false

        // OR lógico (||)
        System.out.println("a || b = " + (a || b)); // true

        // NOT lógico (!)
        System.out.println("!a = " + (!a)); // false
        System.out.println("!b = " + (!b)); // true

        // XOR lógico (^)
        System.out.println("a ^ b = " + (a ^ b)); // true

        // AND lógico sin cortocircuito (&)
        System.out.println("a & b = " + (a & b)); // false

        // OR lógico sin cortocircuito (|)
        System.out.println("a | b = " + (a | b)); // true
        
    }
    
}
