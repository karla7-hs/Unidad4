import java.util.Scanner;

public class CalculadoraPromedio {

    // 1. Definición de la Función/Método
    /**
     * Función que calcula el promedio de los elementos de un arreglo de flotantes.
     * @param arreglo El arreglo de números flotantes (calificaciones).
     * @param tamano El número total de elementos en el arreglo.
     * @return El promedio de los elementos del arreglo.
     */
    public static double calcularPromedio(double[] arreglo, int tamano) {
        double suma = 0.0; // Variable para acumular la suma de los elementos

        // Validación de tamaño para evitar división por cero
        if (tamano == 0) {
            return 0.0;
        }

        // 2. Ciclo Determinado (for)
        // Recorre el arreglo desde el índice 0 hasta el 'tamano' - 1.
        for (int i = 0; i < tamano; i++) {
            suma += arreglo[i]; // Acumula el valor de cada elemento en 'suma'
        }

        // 3. Retorno del Resultado
        // Calcula el promedio dividiendo la suma total entre el número de elementos.
        return suma / tamano;
    }

    // 4. Programa Principal (main)
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int NUM_CALIFICACIONES = 5; // Constante para el tamaño del arreglo

        // Declaración del Arreglo de flotantes (double)
        // 'new double[NUM_CALIFICACIONES]' crea un arreglo vacío de 5 posiciones.
        double[] calificaciones = new double[NUM_CALIFICACIONES];

        // Llenar el Arreglo (Entrada/Salida)
        System.out.println("--- Ingresa 5 calificaciones ---");
        for (int i = 0; i < NUM_CALIFICACIONES; i++) {
            System.out.print("Ingresa la calificación #" + (i + 1) + ": ");
            calificaciones[i] = scanner.nextDouble(); // Almacena la calificación en el índice i
        }

        // Llamada a la Función
        double promedioFinal = calcularPromedio(calificaciones, NUM_CALIFICACIONES);

        // Salida del Resultado
        // Se utiliza String.format para mostrar el resultado con dos decimales para mayor claridad.
        System.out.println("\nEl promedio de las " + NUM_CALIFICACIONES + " calificaciones es: *" + String.format("%.2f", promedioFinal) + "*");

        scanner.close();
    }
}