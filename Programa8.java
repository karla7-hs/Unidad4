import java.util.Scanner;

public class BusquedaNumero {
    public static void main(String[] args) {
        // 1. Declaración de Arreglo y Variables
        Scanner scanner = new Scanner(System.in);
        int[] datos = {15, 23, 8, 42, 10, 51, 19}; // Arreglo de 7 números
        int numBuscar; // Número que el usuario desea buscar
        int indice = 0; // Índice de recorrido del arreglo, inicializado a 0.
        boolean encontrado = false; // Bandera para saber si se encontró o no

        System.out.print("Arreglo: ");
        for (int num : datos) { // Ciclo for-each para imprimir el arreglo
            System.out.print(num + " ");
        }
        System.out.println();

        System.out.print("Ingresa el número a buscar: ");
        numBuscar = scanner.nextInt();

        // 2. Ciclo de Búsqueda (while)
        // El ciclo se ejecuta MIENTRAS el índice esté dentro de los límites del arreglo.
        while (indice < datos.length) {
            // 3. Condicional de Verificación (if)
            if (datos[indice] == numBuscar) {
                // Si el elemento en el índice actual es el número buscado
                encontrado = true; // Cambia la bandera
                System.out.println("¡Número encontrado en la posición (índice): " + indice + "!");
                break; // **Sentencia de Salida: Termina inmediatamente el ciclo while.
            }

            indice++; // Incrementa el índice para pasar al siguiente elemento
        }

        // 4. Resultado Final (if)
        // Se ejecuta si el ciclo terminó y la bandera 'encontrado' sigue siendo false.
        if (!encontrado) {
            System.out.println("El número " + numBuscar + " no se encontró en el arreglo.");
        }

        scanner.close();
    }
}
