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


        // Cálculo del total sin impuestos

        double total = producto1 + producto2;

        
        // Cálculo del impuesto del 21%

        double impuesto = total * 0.21;


        // Total con impuestos incluidos

        double totalImpuesto = total + impuesto;


        // Resultado

        System.out.println("La factura " + "'" + nombreFactura + "'" + " tiene un total bruto de " + total + "€, con un impuesto de " + impuesto + "€. El monto después del impuesto es de " + totalImpuesto + "€.");


        // Cierre de scanner

        scanner.close();
    }
}
