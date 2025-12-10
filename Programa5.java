import java.util.Scanner;

public class ClasificadorCalificaciones {

    // 1. Definición de la Función/Método
    /**
     * Función que clasifica una calificación numérica en una categoría de texto.
     * @param calificacion El valor numérico de la calificación (0-100).
     * @return Una cadena de texto con la clasificación ("Sobresaliente", "Notable", etc.).
     */
    public static String clasificarCalificacion(int calificacion) {
        // Validación de rango (opcional pero recomendable)
        if (calificacion < 0 || calificacion > 100) {
            return "Calificación fuera de rango (0-100)";
        }

        // 2. Estructura Condicional Anidada (if-else if)
        if (calificacion >= 90) { // Si la calificación es 90 o más
            return "Sobresaliente";
        } else if (calificacion >= 80) { // Si no es >= 90, pero sí es 80 o más (80-89)
            return "Notable";
        } else if (calificacion >= 70) { // Si no es >= 80, pero sí es 70 o más (70-79)
            return "Aprobatorio";
        } else {
            // Si no cumple ninguna de las condiciones anteriores (0-69)
            return "Reprobatorio";
        }
    }

    // 3. Programa Principal (main)
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada de la calificación
        System.out.print("Ingresa la calificación numérica (0-100): ");
        // Se usa int porque las categorías son para números enteros
        int calificacionUsuario = scanner.nextInt();

        // Llamada a la Función
        String resultadoClasificacion = clasificarCalificacion(calificacionUsuario);

        // Salida del Resultado
        System.out.println("La clasificación para la calificación " + calificacionUsuario + " es: *" + resultadoClasificacion + "*");

        scanner.close();
    }
}