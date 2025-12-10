import java.util.Scanner;

public class GeneradorSecuencia {

    // 1. Definición de la Función/Método
    /**
     * Imprime una secuencia de números de 1 hasta N, reemplazando por "Par" o "Impar".
     * @param N El número entero positivo hasta donde se generará la secuencia.
     */
    public static void generarSecuencia(int N) {
        if (N <= 0) {
            System.out.println("El número debe ser positivo.");
            return;
        }

        System.out.println("Secuencia hasta " + N + ":");

        // 2. Ciclo Determinado (for)
        // Recorre desde 1 hasta N, incluyendo N.
        for (int i = 1; i <= N; i++) {

            // 3. Condicional para Verificar Paridad
            // El operador módulo (%) devuelve el residuo de una división.
            // Si el residuo al dividir por 2 es 0, es PAR.
            if (i % 2 == 0) {
                System.out.print("Par" + (i < N ? ", " : ""));
            } else {
                // Si el residuo es 1, es IMPAR.
                System.out.print("Impar" + (i < N ? ", " : ""));
            }
        }
        System.out.println(); // Salto de línea al final de la secuencia
    }

    // 4. Programa Principal (main)
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa un número entero positivo (N) para la secuencia: ");
        int numeroN = scanner.nextInt();

        // Llamada a la Función
        generarSecuencia(numeroN);

        scanner.close();
    }
}
