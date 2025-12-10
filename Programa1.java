import java.util.Scanner; // Importa la clase Scanner para leer la entrada del usuario

public class CalculadoraArea {
    public static void main(String[] args) {
        // 1. Declaración de Variables y Entrada/Salida
        Scanner scanner = new Scanner(System.in); // Crea un objeto Scanner
        double area = 0.0; // Variable para almacenar el resultado del área. Inicializada a 0.0.

        // Muestra el menú de opciones al usuario
        System.out.println("--- Calculadora de Área ---");
        System.out.println("1. Círculo");
        System.out.println("2. Rectángulo");
        System.out.print("Elige una opción (1 o 2): ");
        int opcion = scanner.nextInt(); // Lee la opción elegida por el usuario

        // 2. Estructura Condicional (if-else if)
        if (opcion == 1) {
            // Lógica para Círculo
            System.out.print("Ingresa el radio del círculo: ");
            double radio = scanner.nextDouble(); // Pide y lee el radio
            // Cálculo del área: A = π * r^2. Math.PI es una constante de Java para π.
            area = Math.PI * radio * radio;
            System.out.println("El área del Círculo es: " + area);
        } else if (opcion == 2) {
            // Lógica para Rectángulo
            System.out.print("Ingresa la base del rectángulo: ");
            double base = scanner.nextDouble(); // Pide y lee la base
            System.out.print("Ingresa la altura del rectángulo: ");
            double altura = scanner.nextDouble(); // Pide y lee la altura
            // Cálculo del área: A = b * h
            area = base * altura;
            System.out.println("El área del Rectángulo es: " + area);
        } else {
            // Opción inválida
            System.out.println("Opción no válida.");
            scanner.close(); // Cierra el Scanner antes de salir del programa
            return; // Termina la ejecución del método main
        }

        // 3. Condicional para evaluar el tamaño del área
        if (area > 100) {
            System.out.println("El área calculada es MAYOR que 100 unidades cuadradas.");
        } else if (area < 100) {
            System.out.println("El área calculada es MENOR que 100 unidades cuadradas.");
        } else {
            System.out.println("El área calculada es IGUAL a 100 unidades cuadradas.");
        }

        scanner.close(); // Cierra el objeto Scanner al final del programa
    }
}