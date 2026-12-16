import java.util.Scanner;

public class DetalleDeFactura {
    public static void main(String[] args) {

        // Llamada a Scanner

        Scanner scanner = new Scanner(System.in);


        //Recepción de datos

        System.out.println("Indica el nombre de la factura:");
        String nombreFactura = scanner.nextLine();

        System.out.println("Introduce el precio del primer producto:");
        double producto1 = scanner.nextDouble();

        System.out.println("Introduce el precio del segundo producto:");
        double producto2 = scanner.nextDouble();


        // Cálculo del total

        Double total = producto1 + producto2;

        // Impuesto del 19%

        Double impuesto = total * 0.19;


        // Valor con impuesto del 19%

        Double totalImpuesto = total + impuesto;


        // Resultado

        System.out.println("La factura " + "'" + nombreFactura + "'" + " tiene un total bruto de " + total + "€, con un impuesto de " + impuesto + "€. El monto después del impuesto es de " + totalImpuesto + "€.");


        // Cierre de scanner

        scanner.close();
    }
}
