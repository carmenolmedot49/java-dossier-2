import java.util.Scanner;

public class ConversorSistemasNumericosConsola {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {
            // Entrada de datos en consola
            System.out.println("Ingresa un número entero:");
            String numeroStr = scanner.nextLine();

            // Conversión de String a int
            int numeroDecimal = Integer.parseInt(numeroStr);

            // Número decimal
            System.out.println("Número decimal: " + numeroDecimal);

            // Número binario
            String numeroBinario = Integer.toBinaryString(numeroDecimal);
            System.out.println("El número binario de " + numeroDecimal + " es " + numeroBinario);

            // Número octal
            String numeroOctal = Integer.toOctalString(numeroDecimal);
            System.out.println("El número octal de " + numeroDecimal + " es " + numeroOctal);

            // Número hexadecimal
            String numeroHexadecimal = Integer.toHexString(numeroDecimal);
            System.out.println("El número hexadecimal de " + numeroDecimal + " es " + numeroHexadecimal);

        } catch (NumberFormatException e) {
            System.out.println("Error. Debe ingresar un número entero.");
            main(args);
            return;
        }

        scanner.close();
    }
}
