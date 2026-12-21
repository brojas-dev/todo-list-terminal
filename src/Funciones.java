import java.util.Scanner;

public class Funciones {
    public static int leerEntero(Scanner scanner, String mensaje){
        while (true){
            try {
                System.out.print(mensaje);
                String texto = scanner.nextLine();      // 1. Guarda el texto
                int numero = Integer.parseInt(texto);   // 2. Lo convierte a número (si falla, salta al catch)

                return numero;                          // 3. Si no falló, entrega el número y cierratodo
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingresa un número entero válido.");
            }
        }
    }
    public static String leerString(Scanner scanner, String mensaje){
        while (true){
            System.out.print(mensaje);
            String texto = scanner.nextLine().trim();      // 1. Guarda el texto

            if (!texto.isEmpty()){
                return texto;
            } else {
                System.out.println("Error: El texto no puede estar vacío. Intenta de nuevo.");
            }
        }
    }
}
