import java.util.Arrays;
import java.util.Scanner;

public class MenuEstadisticasNotas {
    public static void main(String[] args) {

        // Entrada scanner
        Scanner scanner = new Scanner(System.in);


        // Solicitar notas

        System.out.println("¿Cúantas notas vas a guardar? ");
        int cantidad = scanner.nextInt();


        // Se guardan en un array

        int[] notas = new int[cantidad];


        // Recorrer el array

        int i = 0;

        for (i = 0; i < notas.length; i++) {

            // Solicitamos las notas y si no están entre 0 y 10 las volvemos a pedir

            System.out.println("Ingresa las notas redondeadas: ");
            int nota = scanner.nextInt();

            while (nota < 0 || nota > 10 ){
                System.out.println("Nota no válida. Las notas son entre 0 y 10. Inténtalo de nuevo: ");
                nota = scanner.nextInt();
            }

            // Guardamos la nota

            notas[i] = nota;
        }


        // Menú

        int opcion = 0;

        while (opcion != 4) {
            System.out.println("Elige una opción: ");
            System.out.println("1. Ver notas y calificación");
            System.out.println("2. Estadísticas");
            System.out.println("3. Ver aprobados y suspensos");
            System.out.println("4. Salir");

            opcion = scanner.nextInt();

            switch (opcion) {
                case 1 -> System.out.println("Las notas son: " + Arrays.toString(notas));
                case 2 -> {

                    int suma = 0;
                    int max = notas[0];
                    int min = notas[0];

                    for (i = 0; i<notas.length; i++) {

                        suma = suma + notas[i];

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
                case 3 -> {
                    for (i = 0; i < notas.length; i++){
                        switch (notas[i]) {
                            case 0, 1, 2, 3, 4 -> System.out.println("Nota " + notas[i] + ": Suspenso");
                            case 5, 6 -> System.out.println("Nota " + notas[i] + ": Aprobado");
                            case 7, 8 -> System.out.println("Nota " + notas[i] + ": Notable");
                            case 9, 10 -> System.out.println("Nota " + notas[i] + ": Sobresaliente");
                            default -> System.out.println("Nota no válida");
                        }
                    }
                }
                case 4 -> System.out.println("¡Hasta luego!");
                default -> System.out.println("Opción no válida. Inténtalo de nuevo: ");
            }
        }

        // Salida scanner

        scanner.close();

    }
}
