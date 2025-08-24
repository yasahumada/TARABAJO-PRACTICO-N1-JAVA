import java.util.Scanner;

public class DatosPersonales2 {
    public static void main(String[] args) {
        // Crear un objeto Scanner para leer desde teclado
        Scanner sc = new Scanner(System.in);

        // Pedir nombre
        System.out.print("Ingresa tu nombre: ");
        String nombre = sc.nextLine();  // lee una línea de texto

        // Pedir edad
        System.out.print("Ingresa tu edad: ");
        int edad = sc.nextInt();  // lee un número entero

        // Mostrar en pantalla
        System.out.println("Tu nombre es: " + nombre);
        System.out.println("Tu edad es: " + edad );

        // Cerrar el Scanner 
        sc.close();
    }
}

