import java.util.Scanner;

public class ClasificadorNota {

    public static void main(String[] args) {

        // Entrada scanner

        Scanner scanner = new Scanner(System.in);

        // Solicitud de la nota

        System.out.println("¿Qué nota has obtenido? ");
        int nota = scanner.nextInt();

        // Clasificación de la nota con switch

        switch (nota) {
            case 0, 1, 2, 3, 4 -> System.out.println("Tu nota es un Suspenso");
            case 5, 6 -> System.out.println("Tu nota es un Aprobado");
            case 7, 8 -> System.out.println("Tu nota es un Notable");
            case 9, 10 -> System.out.println("Tu nota es un Sobresaliente");
            default -> System.out.println("Nota no válida");
        }

        // Salida scanner

        scanner.close();
    }
}
