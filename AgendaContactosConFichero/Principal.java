package AgendaContactosConFichero;

import AgendaContactos.Contactos;
import AgendaContactos.GestionContactos;

import java.util.Scanner;


public class Principal {
    public static void main(String[] args) {

        AgendaContactos.GestionContactos gestor = new GestionContactos();

        // Entrada scanner
        Scanner scanner = new Scanner(System.in);

        // Variables

        int opcion;
        int edad;
        String nombre;
        String email;

        // Lógica de la aplicación

        do {
            System.out.println("1. Añadir contacto");
            System.out.println("2. Buscar contacto");
            System.out.println("3. Eliminar contacto");
            System.out.println("4. Mostrar todos");
            System.out.println("5. Salir");

            opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {

                // Al elegir la opción 1, se solicitarán los tres datos del contacto
                // y, si el email no está repetido, se añadirá.

                case 1 -> {
                    System.out.println("Nombre: ");
                    nombre = scanner.nextLine();

                    System.out.println("Edad: ");
                    edad = Integer.parseInt(scanner.nextLine());

                    System.out.println("Email: ");
                    email = scanner.nextLine();

                    if (gestor.agregar(nombre, edad, email)) {
                        System.out.println("Contacto añadido correctamente.");
                    } else {
                        System.out.println("Ya existe un contacto con ese email.");
                    }
                }

                // Al elegir la opción 2, se solicitará el email para realizar la búsqueda.
                // Si se encuentra, se mostrarán todos los datos del contacto.

                case 2 -> {
                    System.out.println("Email: ");
                    email = scanner.nextLine();

                    AgendaContactos.Contactos contacto = gestor.buscar(email);

                    // Si es null, es que no se ha encontrado

                    if (contacto == null) {
                        System.out.println("No se encontró el contacto.");
                    } else {
                        System.out.println(contacto.getNombre() + "-" +
                                contacto.getEmail() + "-" +
                                contacto.getEdad());
                    }

                }



                        // Con la opción 3, se solicitará el email y se eliminará el contacto
                        // que tenga dicha clave asociada.

                case 3 -> {

                    System.out.println("Email: ");
                    email = scanner.nextLine();

                    if (gestor.eliminar(email)) {
                        System.out.println("Contacto eliminado.");
                    } else {
                        System.out.println("No se encontró el contacto.");
                    }

                }



                          // Con la opción 4, se mostrarán los datos de todos los contactos.

                case 4 -> {
                    AgendaContactos.Contactos[] todos = gestor.recuperarContactos();

                    for (Contactos contacto : todos) {
                        System.out.println(
                                contacto.getNombre() + "-" +
                                        contacto.getEmail() + "-" +
                                        contacto.getEdad());
                    }

                }

                          // Con la opción 5, se abandonará el programa.
                 case 5 -> System.out.println("¡Hasta luego!");
                default -> System.out.println("Entrada no válida. Inténtalo de nuevo.");
            }


        } while (opcion != 5);


    }

}
