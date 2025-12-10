import java.util.Scanner;

public class ValidadorContrasena {
    public static void main(String[] args) {
        // 1. Variables y Constante de Contraseña
        Scanner scanner = new Scanner(System.in);
        // Define la contraseña estática, marcada como final para indicar que no cambiará.
        final String CONTRASENA_CORRECTA = "ingenieria2025";
        int intentos = 0; // Contador de intentos, inicializado a 0.
        boolean accesoConcedido = false; // Bandera para controlar el estado de acceso.

        // 2. Ciclo de Validación (while)
        // El ciclo se ejecuta MIENTRAS los intentos sean menores a 3 Y el acceso no se haya concedido.
        while (intentos < 3 && !accesoConcedido) {
            System.out.print("Intento " + (intentos + 1) + " de 3. Introduce la contraseña: ");
            String contrasenaIngresada = scanner.nextLine(); // Lee la entrada del usuario

            // 3. Condicional de Verificación (if-else)
            // .equals() se usa para comparar el contenido de dos cadenas (Strings) en Java.
            if (contrasenaIngresada.equals(CONTRASENA_CORRECTA)) {
                accesoConcedido = true; // Si es correcta, cambia la bandera a true
            } else {
                System.out.println("Contraseña incorrecta. Inténtalo de nuevo.");
                intentos++; // Incrementa el contador de intentos fallidos
            }
        }

        // 4. Resultado Final (if-else)
        if (accesoConcedido) {
            System.out.println("Acceso concedido"); // Se muestra si la bandera es true
        } else {
            // Se muestra si la bandera es false (después de 3 intentos)
            System.out.println("Acceso denegado. Contacte a soporte.");
        }

        scanner.close();
    }
}
