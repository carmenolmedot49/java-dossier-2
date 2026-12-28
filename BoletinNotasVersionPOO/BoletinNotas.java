package BoletinNotasVersionPOO;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class BoletinNotas {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        // Lista de objetos Alumno
        List<Alumno> alumnos = new ArrayList<>();

        // Registrar dos alumnos
        for (int i = 0; i < 2; i++) {

            System.out.println("Escribe el nombre del alumno:");
            String nombre = scanner.nextLine().trim().toLowerCase();

            // Crear un objeto Alumno
            Alumno alumno = new Alumno(nombre);

            // Introducir dos notas
            for (int j = 0; j < 2; j++) {

                double nota = leerNota();
                alumno.agregarNota(nota);
            }

            // Guardar el alumno en la lista
            alumnos.add(alumno);
        }

        // Mostrar boletín
        mostrarBoletin(alumnos);

        scanner.close();
    }


    // Metodo para leer y validar una nota
    public static double leerNota() {

        while (true) {

            try {

                System.out.println("Escribe la nota:");
                double nota = scanner.nextDouble();
                scanner.nextLine();

                if (nota >= 0 && nota <= 10) {
                    return nota;
                }

                System.out.println("La nota debe estar entre 0 y 10.");

            } catch (InputMismatchException e) {

                System.out.println("Entrada no válida. Introduce un número.");
                scanner.nextLine();
            }
        }
    }


    // Metodo para mostrar el boletín
    public static void mostrarBoletin(List<Alumno> alumnos) {

        System.out.println("--------");
        System.out.println("BOLETÍN DE NOTAS");
        System.out.println("--------");

        // Expresión lambda para recorrer los alumnos
        alumnos.forEach(alumno ->
                System.out.printf("- %s: %.2f%n",
                        alumno.getNombre(),
                        alumno.calcularMedia())
        );

        // Mostrar todas las notas
        System.out.println("Notas de los alumnos:");

        alumnos.forEach(alumno ->
                System.out.println(alumno.getNombre() + ": " + alumno.getNotas())
        );
    }
}