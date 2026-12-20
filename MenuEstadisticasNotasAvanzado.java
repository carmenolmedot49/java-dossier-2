// Versión mejorada de MenuEstadisticasNotas.java: refactorizado con métodos y manejo de excepciones (try-catch).

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class MenuEstadisticasNotasAvanzado {
    public static void main(String[] args) {

        // Entrada scanner
        Scanner scanner = new Scanner(System.in);


        // Solicitar notas

        int cantidad = ExcepcionEntero(scanner, "¿Cúantas notas vas a guardar? "); // No ponemos el scanner.nextInt() porque ya lo tenemos abajo en el metodo donde manejamos la excepcion


        // Se guardan en un array

        int[] notas = new int[cantidad];


        // Recorrer el array

        int i = 0;

        for (i = 0; i < notas.length; i++) {

            // Solicitamos las notas y si no están entre 0 y 10 las volvemos a pedir

            int nota = ExcepcionEntero(scanner, "Ingresa las notas redondeadas: ");

            while (nota < 0 || nota > 10 ){
                nota = ExcepcionEntero(scanner,"Nota no válida. Las notas son entre 0 y 10. Inténtalo de nuevo: ");
            }

            // Guardamos la nota

            notas[i] = nota;
        }


        // Menú

        int opcion = 0;

        while (opcion != 4) {
            mostrarMenu();

            opcion = ExcepcionEntero(scanner, "Elige una opción: ");

            switch (opcion) {
                case 1 -> System.out.println("Las notas son: " + Arrays.toString(notas));
                case 2 -> mostrarEstadisticas(notas);
                case 3 -> mostrarCalificaciones(notas);
                case 4 -> System.out.println("¡Hasta luego!");
                default -> System.out.println("Opción no válida. Inténtalo de nuevo: ");
            }
        }

        // Salida scanner

        scanner.close();

    }


    // MÉTODOS

        // Case 1: mostrar el menú

    static void mostrarMenu() {
        System.out.println("1. Ver notas y calificación");
        System.out.println("2. Estadísticas");
        System.out.println("3. Ver aprobados y suspensos");
        System.out.println("4. Salir");
    }

        // Case 2: mostrar las estadísticas: suma de las notas, nota máxima, nota mínima y media de las notas

    static void mostrarEstadisticas(int[] notas) {
        int suma = calcularSuma(notas);
        int max = notas[0];
        int min = notas[0];

        for (int i = 0; i<notas.length; i++) {

            if (notas[i] > max) {
                max = notas[i];
            }
            if (notas[i] < min){
                min = notas[i];
            }
        }

        double media = (double) suma / notas.length;

        System.out.println("Suma: " + suma);
        System.out.println("Media: " + media);
        System.out.println("Nota mínima: " + min);
        System.out.println("Nota máxima: " + max);
    }

        // Case 3: mostrar calificaciones, cuales son aprobadas, suspensas, notables y sobresalientes

    static void mostrarCalificaciones(int[]notas) { // Se pone int[] porque vamos a recorrer un array
        for (int i = 0; i < notas.length; i++){
            switch (notas[i]) {
                case 0, 1, 2, 3, 4 -> System.out.println("Nota " + notas[i] + ": Suspenso");
                case 5, 6 -> System.out.println("Nota " + notas[i] + ": Aprobado");
                case 7, 8 -> System.out.println("Nota " + notas[i] + ": Notable");
                case 9, 10 -> System.out.println("Nota " + notas[i] + ": Sobresaliente");
                default -> System.out.println("Nota no válida");
            }
        }
    }

    // Calcular la suma

    static int calcularSuma(int[] notas) {
        int suma = 0;

        for (int i = 0; i<notas.length; i++) {
            suma = suma + notas[i];
        }

        return suma;
    }

    // Excepciones

        // Como estamos solicitando números enteros, haremos un try-catch para que el programa no de error si el usuario escribe otra cosa que no sea un entero

    static int ExcepcionEntero (Scanner scanner, String mensaje) {
        while (true){
            System.out.println(mensaje);
            try {
                int numero = scanner.nextInt(); // Se lee el entero y se guarda
                return numero; // Devuelve el número y acaba el método
            } catch (InputMismatchException e) {
                System.out.println("Entrada no válida. Tienes que indicar un número sin decimales.");
                scanner.nextLine(); // Limpia lo que se escribió mal para no repetir el bucle infinito.
            }
        }

    }

}
