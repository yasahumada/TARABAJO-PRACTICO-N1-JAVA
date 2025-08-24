import java.util.Scanner;
//parte A
public class DivisionEntera {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa el primer número: ");
        int num1 = scanner.nextInt();
        
        System.out.print("Ingresa el segundo número: ");
        int num2 = scanner.nextInt();
        
        int resultado = num1 / num2; // División entera
        System.out.println("Resultado (entero): " + resultado);
    }
}
