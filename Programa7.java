public class ContadorVocales {
    public static void main(String[] args) {
        // 1. Declaración e Inicialización del Arreglo
        // 'char[]' define un arreglo de caracteres, inicializado con 10 letras minúsculas.
        char[] letras ={'f', 'o', 't', 'o', 'g', 'r', 'a', 'f', 'i', 'a'};
        int contadorVocales = 0; // Variable para almacenar el conteo, inicializada a 0.

        System.out.print("Arreglo de caracteres: ");
        for (int i = 0; i < letras.length; i++) {
            System.out.print(letras[i] + " ");
        }
        System.out.println(); // Salto de línea

        // 2. Ciclo for para Recorrer el Arreglo
        for (int i = 0; i < letras.length; i++) {
            char letraActual = letras[i]; // Obtiene el caracter en el índice actual

            // 3. Estructura Condicional (if) para Comprobar Vocal
            // Se comprueba si el caracter es igual a 'a' O 'e' O 'i' O 'o' O 'u'.
            if (letraActual == 'a' || letraActual == 'e' || letraActual == 'i' || letraActual == 'o' || letraActual == 'u') {
                contadorVocales++; // Si es una vocal, incrementa el contador
                // Alternativamente, se podría usar un switch
                /*
                switch (letraActual) {
                    case 'a':
                    case 'e':
                    case 'i':
                    case 'o':
                    case 'u':
                        contadorVocales++;
                        break;
                }
                */
            }
        }

        // 4. Salida del Resultado
        System.out.println("Total de vocales encontradas: " + contadorVocales);
    }
}
