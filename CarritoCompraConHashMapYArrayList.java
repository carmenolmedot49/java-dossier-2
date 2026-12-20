import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class CarritoCompraConHashMapYArrayList {
    public static void main(String[] args) {

        // Entrada scanner

        Scanner scanner = new Scanner(System.in);


        // Crear el HashMap

        HashMap<String, Double> productos = new HashMap<>();

        // Guardar clave y valor

        productos.put("pan", 1.2);
        productos.put("leche", 1.1);
        productos.put("huevos", 2.5);
        productos.put("manzanas", 1.8);

        // Mostramos el catálogo por pantalla

        System.out.println("Productos disponibles: " + productos.keySet());


        // Crear el carrito con ArrayList

            // Se piden los productos

        System.out.println("Elige los productos que necesites. Escribe 'fin' para finalizar la compra: ");
        String productoElegido = scanner.nextLine().trim().toLowerCase();

            // Se crea la lista vacía

        ArrayList<String> carrito = new ArrayList<>();

            // Bucle para que se puedan añadir productos hasta que el usuario escriba "fin"

        while (!productoElegido.equals("fin")) {
            if (productos.containsKey(productoElegido)) {
                carrito.add(productoElegido);
                System.out.println("Producto '" + productoElegido + "' añadido al carrito.");
            } else {
                System.out.println("Lo siento. Este artículo no está disponible en este momento.");
            }

            System.out.println("Elige otro producto o escribe 'fin'.");
            productoElegido = scanner.nextLine().trim().toLowerCase();
        }


        // Carrito de la compra

        System.out.println("Compra finalizada con los siguientes productos: " + carrito + ".");


        // Ticket de compra

        double total = 0;

        System.out.println("--------");
        System.out.println("TICKET DE COMPRA");
        System.out.println("--------");

        for (String item : carrito) {
            double precio = productos.get(item);
            System.out.printf("- %s: %.2f€%n", item, precio);
            total += precio;
        }

        System.out.printf("Total a pagar: %.2f€%n", total);


        //  Salida scanner

        scanner.close();

    }
}
