import java.util.Scanner;

public class ConversorUnidades {
    public static void main(String[] args) {
        // 1. Variables y Entrada/Salida
        Scanner scanner = new Scanner(System.in);
        double valorEntrada; // Valor a convertir
        double resultado = 0.0; // Almacena el resultado de la conversión
        String unidadResultado = ""; // Almacena la unidad de medida del resultado

        System.out.print("Ingresa el valor numérico a convertir: ");
        valorEntrada = scanner.nextDouble();

        // Muestra el menú de conversión
        System.out.println("\n--- Menú de Conversión ---");
        System.out.println("1. Kilómetros a Millas");
        System.out.println("2. Centígrados a Fahrenheit");
        System.out.println("3. Metros a Pies");
        System.out.print("Elige una opción (1, 2 o 3): ");
        int opcion = scanner.nextInt();

        // 2. Estructura Condicional de Múltiples Caminos (switch)
        switch (opcion) {
            case 1:
                // Kilómetros a Millas: 1 km = 0.621371 mi
                resultado = valorEntrada * 0.621371;
                unidadResultado = " millas (mi)";
                break; // El 'break' sale del switch después de ejecutar el código del 'case'
            case 2:
                // Centígrados a Fahrenheit: F = C * 9/5 + 32
                resultado = valorEntrada * 9/5 + 32;
                unidadResultado = " Fahrenheit (°F)";
                break;
            case 3:
                // Metros a Pies: 1 m = 3.28084 ft
                resultado = valorEntrada * 3.28084;
                unidadResultado = " pies (ft)";
                break;
            default:
                // Si la opción no coincide con ningún 'case', se ejecuta el 'default'
                System.out.println("Opción no válida.");
                scanner.close();
                return; // Termina la ejecución
        }

        // 3. Salida del Resultado
        System.out.println("\nEl resultado de la conversión es: " + resultado + unidadResultado);

        scanner.close();
    }
}
