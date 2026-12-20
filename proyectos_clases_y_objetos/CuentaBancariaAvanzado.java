// Versión mejorada de CuentaBancaria.java: refactorizado con manejo de excepciones (try-catch) y entrada de datos en consola con Scanner.


package proyectos_clases_y_objetos;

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

        // Creación de cuentas

        CuentaBancariaAvanzado c1 = new CuentaBancariaAvanzado("Carmen", 1490);
        CuentaBancariaAvanzado c2 = new CuentaBancariaAvanzado("Iván", 4623);


        // Información sobre la cuenta bancaria 1

            // Mostrar el saldo

        c1.mostrarSaldo();

            // Operación que se va a realizar

        System.out.println("¿Qué operación deseas realizar? ");
        System.out.println("1. Retirar \n 2. Ingresar");

        int opcion = 1;

        switch (opcion) {
            case 1-> c1.retirar(30);
            case 2-> c1.ingresar(569);
            default -> System.out.println("Operación no válida");
        }




        // Información sobre la cuenta bancaria 2

            // Mostrar el saldo

        c2.mostrarSaldo();

            // Operación que se va a realizar

        System.out.println("¿Qué operación deseas realizar? ");
        System.out.println("1. Retirar \n 2. Ingresar");

        int opcion2 = 2;

        switch (opcion2) {
            case 1-> c2.retirar(200);
            case 2-> c2.ingresar(655);
            default -> System.out.println("Operación no válida");
        }

    }
}
