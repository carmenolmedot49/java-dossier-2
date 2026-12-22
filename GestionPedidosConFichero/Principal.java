package GestionPedidosConFichero;

import java.time.LocalDate;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        GestionPedidos gestion = new GestionPedidos();

        int opcion;

        do {

            System.out.println("\n--- GESTIÓN DE PEDIDOS ---");
            System.out.println("1. Nuevo pedido");
            System.out.println("2. Pedido mayor");
            System.out.println("3. Total facturado");
            System.out.println("4. Pedidos entre fechas");
            System.out.println("5. Salir");
            System.out.print("Selecciona una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:

                    System.out.print("Introduce el producto: ");
                    String producto = scanner.nextLine();

                    System.out.print("Introduce el precio unitario: ");
                    double precio = scanner.nextDouble();

                    System.out.print("Introduce las unidades: ");
                    int unidades = scanner.nextInt();

                    System.out.print("Introduce la fecha (AAAA-MM-DD): ");
                    LocalDate fecha = LocalDate.parse(scanner.next());

                    if (gestion.agregar(producto, precio, unidades, fecha)) {
                        System.out.println("Pedido guardado correctamente.");
                    } else {
                        System.out.println("No se ha podido guardar el pedido.");
                    }

                    break;

                case 2:

                    Pedidos mayor = gestion.pedidoMayor();

                    if (mayor != null) {

                        System.out.println("Pedido con más unidades:");
                        System.out.println("Producto: " + mayor.getProducto());
                        System.out.println("Precio: " + mayor.getPrecioUnitario());
                        System.out.println("Unidades: " + mayor.getUnidades());
                        System.out.println("Fecha: " + mayor.getFecha());

                    } else {
                        System.out.println("No hay pedidos registrados.");
                    }

                    break;

                case 3:

                    double total = gestion.totalFacturado();

                    System.out.println("Total facturado: " + total + " euros");

                    break;

                case 4:

                    System.out.print("Introduce la fecha inicial (AAAA-MM-DD): ");
                    LocalDate fechaInicio = LocalDate.parse(scanner.next());

                    System.out.print("Introduce la fecha final (AAAA-MM-DD): ");
                    LocalDate fechaFin = LocalDate.parse(scanner.next());

                    Pedidos[] pedidos = gestion.pedidosEntreFechas(fechaInicio, fechaFin);

                    if (pedidos.length > 0) {

                        for (Pedidos pedido : pedidos) {

                            System.out.println("--------------------");
                            System.out.println("Producto: " + pedido.getProducto());
                            System.out.println("Precio: " + pedido.getPrecioUnitario());
                            System.out.println("Unidades: " + pedido.getUnidades());
                            System.out.println("Fecha: " + pedido.getFecha());
                        }

                    } else {
                        System.out.println("No hay pedidos entre esas fechas.");
                    }

                    break;

                case 5:

                    System.out.println("Saliendo del programa...");

                    break;

                default:

                    System.out.println("Opción no válida.");
            }

        } while (opcion != 5);

        scanner.close();
    }
}
