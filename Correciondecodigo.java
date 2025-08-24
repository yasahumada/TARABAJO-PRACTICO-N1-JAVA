import java.util.Scanner;
//Se estaba usando scanner.nextInt() para leer un String. nextInt() solo sirve para números enteros.

public class Correciondecodigo {
    public static void main(String[] args) {
        // Creamos el objeto Scanner para leer datos desde el teclado
        Scanner scanner = new Scanner(System.in);

        // Pedimos al usuario que ingrese su nombre
        System.out.print("Ingresa tu nombre: ");

        // Leemos el nombre como String (corrección: antes estaba scanner.nextInt())
        String nombre = scanner.nextLine();

        // Mostramos un saludo en pantalla
        System.out.println("Hola, " + nombre);

        // Cerramos el Scanner
        scanner.close();
    }
}
