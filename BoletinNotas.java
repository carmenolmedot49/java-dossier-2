import java.util.ArrayList;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;

public class BoletinNotas {
    public static void main(String[] args) {

        // Entrada scanner

        Scanner scanner = new Scanner(System.in);


        // Las 3 colecciones
        ArrayList<String> alumnos = new ArrayList<>();
        ArrayList<ArrayList<Double>> todasLasNotas = new ArrayList<>();
        HashMap<String, Double> medias = new HashMap<>();


        // Paso 1: Bucle for para 2 alumnos (i = 0; i < 2; i++)

        // Pedir el nombre del alumno (trim) y añadirlo a 'alumnos'


        for (int i = 0; i < 2; i++) {

            System.out.println("Escribe el nombre del alumno: ");
            String nombre = scanner.nextLine().trim().toLowerCase();
            alumnos.add(nombre);

            // Crear la lista vacía de notas para este alumno (ArrayList<Double> notasAlumno)

            ArrayList<Double> notasAlumno = new ArrayList<>();


            // Paso 2: Bucle for interno para 2 notas (j = 0; j < 2; j++)

            // Pedir la nota con while(true) + try-catch (validar que sea entre 0 y 10)
            // Hay que limpiar el buffer con scanner.nextLine() en el try y en el catch

            for (int j = 0; j < 2; j++) {
                while (true) {

                    try {

                        System.out.println("Escribe la nota: ");
                        double nota = scanner.nextDouble();
                        scanner.nextLine();

                        if (nota >= 0 && nota <= 10) { // Añadir la nota válida a 'notasAlumno'
                            notasAlumno.add(nota);
                            break;
                        }

                    } catch (InputMismatchException e) {
                        System.out.println("Entrada no válida. Introduce un número.");
                        scanner.nextLine();
                    }
                    
                }
                
            }

            // Guardar 'notasAlumno' dentro de la lista 2D 'todasLasNotas'

            todasLasNotas.add(notasAlumno);


            // Calcular la media de este alumno y guardarla en el HashMap 'medias' (put)

            double media = (notasAlumno.get(0) + notasAlumno.get(1)) / 2; // Primero se calcula la media de ese alumno (double media = ...)
            // y se guarda asociada a su nombre en el HashMap (medias.put(nombre, media)).
            // Así, al final solo se imprime el mapa sin volver a calcular nada.
            medias.put(nombre, media);

        }




        // Paso 3: Mostrar el boletín final

            // Imprimir la lista 2D completa ('todasLasNotas')

        System.out.println("Notas 2D: " + todasLasNotas);

            // Recorrer 'medias' con keySet() e imprimir cada alumno y su media con printf (%.2f)

        System.out.println("--------");
        System.out.println("BOLETÍN DE NOTAS");
        System.out.println("--------");

        for (String alumno : medias.keySet()) {
            System.out.printf("- %s: %.2f%n", alumno, medias.get(alumno));
        }


        // Salida scanner

        scanner.close();
    }
}