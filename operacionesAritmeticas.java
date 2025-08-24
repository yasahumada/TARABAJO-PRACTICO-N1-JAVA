import java.util.Scanner;

public class operacionesAritmeticas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pedir dos números
        System.out.print("Ingresa el primer número: ");
        int a = sc.nextInt();

        System.out.print("Ingresa el segundo número: ");
        int b = sc.nextInt();

        // Operaciones
        int suma = a + b;
        int resta = a - b;
        int multiplicacion = a * b;
        int divisionEntera = a / b;                 // División entera (descarta decimales)
        double divisionReal = (double) a / b;       // División con decimales

        // Mostrar resultados
        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("Multiplicación: " + multiplicacion);
        System.out.println("División entera: " + divisionEntera);
        System.out.println("División real: " + divisionReal);

        sc.close();
    }
}

