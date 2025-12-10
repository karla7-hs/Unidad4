public class InversorArreglo {
    public static void main(String[] args) {
        // 1. Declaración e Inicialización del Arreglo
        // 'int[]' define un arreglo de enteros, y se inicializa con 5 valores fijos.
        int[] numeros = {10, 25, 40, 55, 70};

        // La propiedad '.length' devuelve el tamaño del arreglo (5)
        int tamano = numeros.length;

        System.out.println("--- Inversor de Arreglo ---");
        System.out.print("Arreglo original: ");
        // Impresión del arreglo original para comparación
        for (int i = 0; i < tamano; i++) {
            System.out.print(numeros[i] + (i < tamano - 1 ? ", " : ""));
        }
        System.out.println(); // Salto de línea

        // 2. Ciclo for para Inversión
        System.out.print("Arreglo en orden inverso: ");

        // El ciclo comienza en el último índice: 'tamano - 1' (4)
        // Se repite MIENTRAS el índice 'i' sea mayor o igual a 0.
        // El índice se DECREMENTA en cada iteración (i--).
        for (int i = tamano - 1; i >= 0; i--) {
            // Se accede al elemento en la posición 'i'
            System.out.print(numeros[i] + (i > 0 ? ", " : ""));
        }
        System.out.println();
    }
}