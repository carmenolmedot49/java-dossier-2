// Versión mejorada de CuentaBancaria.java: refactorizado con manejo de excepciones (try-catch) y entrada de datos en consola con Scanner.


package proyectos_clases_y_objetos;
import java.util.InputMismatchException;
import java.util.Scanner;

public class CuentaBancariaAvanzado {

    // Atributos

    String titular;
    double saldo;


    // Constructor

    public CuentaBancariaAvanzado(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    // Métodos

        // mostrarSaldo()

    public void mostrarSaldo() {
        System.out.println("La cuenta de " + titular + " tiene " + saldo + "€");
    }

        // Ingresar (double cantidad)

    public void ingresar (double cantidad) {
        saldo = saldo + cantidad;
        System.out.println("Has ingresado " + cantidad + "€, ahora tienes " + saldo + "€");
    }

        // retirar (double cantidad)

    public void retirar (double cantidad) {
        if (cantidad <= saldo) {
            saldo = saldo - cantidad;
            System.out.println("Has retirado " + cantidad + "€. Saldo actual: " + saldo + "€");
        } else {
            System.out.println("Saldo insuficiente para retirar " + cantidad + "€. Saldo actual: " + saldo + "€.");
        }

    }



    public static void main(String[] args) {

        // Entrada scanner

        Scanner scanner = new Scanner(System.in);


        // Creación de cuentas

            // Titular 1

        String titular = leerNombre(scanner, "Imtroduce el nombre del primer titular: ");
        double saldo = leerCantidad(scanner, "Introduce el saldo inicial: ");

            // Titular 2

        String titular2 = leerNombre(scanner, "Introduce el nombre de otro titular: ");
        double saldo2 = leerCantidad(scanner, "Introduce el saldo inicial: ");

        // Información sobre la cuenta bancaria 1

            // Mostrar el saldo

        c1.mostrarSaldo();

            // Operación que se va a realizar

        System.out.println("¿Qué operación deseas realizar? ");

        int opcion1 = leerOpcion(scanner, "1. Retirar");
        int opcion2 = leerOpcion(scanner, "2. Ingresar");


        // Información sobre la cuenta bancaria 2

            // Mostrar el saldo

        c2.mostrarSaldo();

            // Operación que se va a realizar

        System.out.println("¿Qué operación deseas realizar? ");

        int opcion1 = leerOpcion(scanner, "1. Retirar");
        int opcion2 = leerOpcion(scanner, "2. Ingresar");

        // Salida scanner

        scanner.close();

    }

    // EXCEPCIONES

        // Leer titular

    static String leerNombre (Scanner scanner, String mensaje) {
        while (true) {
            System.out.println(mensaje);
            String nombre = scanner.nextLine();

            if (nombre.isEmpty()) {
                System.out.println("El nombre no puede quedar vacío");
            } else if (!nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑüÜ\\s]+$")) {
                System.out.println("El nombre no puede contener símbolos o números. Prueba otra vez:");
            } else {
                return nombre;
            }
        }
    }

        // Leer cantidad

        static double leerCantidad (Scanner scanner, String mensaje) {
            while (true) {
                System.out.println(mensaje);
                try {
                    double cantidad = scanner.nextDouble();
                    scanner.nextLine();

                    if (cantidad < 0) {
                        System.out.println("La cantidad no puede ser menor a 0.");
                    } else {
                        return cantidad;
                    }

                } catch (InputMismatchException e) {
                    System.out.println("Entrada no válida. Introduce la cantidad utilizando un número.");
                }


            }
        }


        // Leer opción

        static int leerOpcion (Scanner scanner, String mensaje) {
            while (true) {
                System.out.println(mensaje);
                try {
                    int numero = scanner.nextInt();
                    scanner.nextLine();
                    if (numero == 1 || numero == 2) {
                        return numero;
                    } else {
                        System.out.println("Entrada no válida. Elige una de las dos opciones.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Entrada no válida, introduce un número.");
                    scanner.nextLine();

                }
            }
        }
}
