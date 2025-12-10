import java.util.Scanner;

public class SumaDeRango {
    public static void main(String[] args) {
        // 1. Variables y Entrada/Salida
        Scanner scanner = new Scanner(System.in);
        int inicioRango; // Variable para el inicio del rango (A)
        int finRango; // Variable para el fin del rango (B)
        long sumaTotal = 0; // Variable para acumular la suma. Usamos 'long' por si la suma es grande.

        // Solicitud de rango con validación simple (A <= B)
        System.out.println("--- Suma de Rango ---");
        do {
            System.out.print("Ingresa el inicio del rango (A, entero positivo): ");
            inicioRango = scanner.nextInt();
            System.out.print("Ingresa el fin del rango (B, entero positivo, A <= B): ");
            finRango = scanner.nextInt();

            if (inicioRango > finRango) {
                System.out.println("Error: El inicio (A) debe ser menor o igual al fin (B). Intenta de nuevo.");
            }
        } while (inicioRango > finRango); // Se repite MIENTRAS la condición sea incorrecta

        // 2. Ciclo Determinado (for)
        // El ciclo comienza en el 'inicioRango' (A), se repite MIENTRAS sea menor o igual al 'finRango' (B),
        // e incrementa el contador 'i' en cada iteración.
        for (int i = inicioRango; i <= finRango; i++) {
            sumaTotal = sumaTotal + i; // Acumula la suma: sumaTotal += i;
        }

        // 3. Salida del Resultado
        System.out.println("\nEl rango a sumar es de " + inicioRango + " a " + finRango + ".");
        System.out.println("La suma de todos los números en el rango es: " + sumaTotal);

        scanner.close();
    }
}
