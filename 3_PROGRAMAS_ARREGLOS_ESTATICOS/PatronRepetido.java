public class PatronRepetido {

    public static void main(String[] args) {

        char[] secuencia = {'A', 'B', 'C', 'A', 'B', 'C', 'A', 'B'};
        boolean tienePatron = false;

        int n = secuencia.length;

        // Probar posibles tamaños de patrón
        for (int tamPatron = 1; tamPatron <= n / 2; tamPatron++) {

            // El tamaño del patrón debe dividir exactamente al arreglo
            if (n % tamPatron != 0) {
                continue;
            }

            boolean patronValido = true;

            // Comparar carácter por carácter
            for (int i = tamPatron; i < n; i++) {
                if (secuencia[i] != secuencia[i % tamPatron]) {
                    patronValido = false;
                    break;
                }
            }

            if (patronValido) {
                tienePatron = true;

                System.out.print("Patrón encontrado: ");
                for (int i = 0; i < tamPatron; i++) {
                    System.out.print(secuencia[i] + " ");
                }
                System.out.println();
                break;
            }
        }

        if (!tienePatron) {
            System.out.println("No existe un patrón repetido.");
        }
    }
}
