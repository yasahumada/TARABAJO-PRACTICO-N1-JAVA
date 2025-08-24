import java.util.Scanner;

public class tabladeprueba {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Pedimos al usuario que ingrese dos números
        System.out.print("Ingresa el primer número: ");
        int a = scanner.nextInt();

        System.out.print("Ingresa el segundo número: ");
        int b = scanner.nextInt();

        // División entera
        int resultadoEntero = a / b;
        System.out.println("División con int (entero): " + resultadoEntero);

        // División decimal usando double
        double resultadoDecimal = (double) a / (double) b;
        System.out.println("División con double (decimal): " + resultadoDecimal);

        // Cerramos el Scanner
        scanner.close();
    }
}
