// Versión mejorada de Alumno.java: refactorizado con manejo de excepciones (try-catch) y entrada de datos en consola con Scanner.

package proyectos_clases_y_objetos;
import java.util.InputMismatchException;
import java.util.Scanner;


public class AlumnoAvanzado {

    // Atributos -- datos que guardamos

    String nombre;
    int nota;


    // Constructor con 'this' -- se llama como la clase, no lleva void porque si lo llevase, Java lo interpretaría como un metodo normal, no como un constructor

    public AlumnoAvanzado(String nombre, int nota) {

        this.nombre = nombre;
        this.nota = nota;

    }

    // Métodos

    // mostrarInfo()

    public void mostrarInfo() { // No ponemos static porque  static es para llamar al metodo sin crear un objeto pero aqui si que lo estamos creando
        System.out.println("El alumno " + nombre + " ha sacado un " + nota);
    }


    // estaAprobado() -- booleano

    boolean estaAprobado() {
        return nota >= 5 && nota <= 10;
    }




    public static void main(String[] args) {

        // Entrada scanner

        Scanner scanner = new Scanner(System.in);


        // Obtención de información

        proyectos_clases_y_objetos.AlumnoAvanzado a1 = new proyectos_clases_y_objetos.AlumnoAvanzado("Carmen", 9);
        proyectos_clases_y_objetos.AlumnoAvanzado a2 = new proyectos_clases_y_objetos.AlumnoAvanzado("Iván", 8);

        // Información sobre el alumno 1

        a1.mostrarInfo();

        if (a1.estaAprobado()) {
            System.out.println("El/La alumno/a " + a1.nombre + " está aprobado/a.");
        } else {
            System.out.println("El/La alumno/a " + a1.nombre + " está suspenso/a.");
        }


        // Información sobre el alumno 2

        a2.mostrarInfo();

        if (a2.estaAprobado()) {
            System.out.println("El/La alumno/a " + a2.nombre + " está aprobado/a.");
        } else {
            System.out.println("El/La alumno/a " + a2.nombre + " está suspenso/a.");
        }


        // Cierre scanner

        scanner.close();



    }


    // EXCEPCIONES

    static int leerNota (Scanner scanner, String mensaje) {
        while (true) {
            System.out.println(mensaje);
            try {
                int numero = scanner.nextInt();
                return numero;
            } catch (InputMismatchException e) {
                System.out.println("Entrada no válida, introduce un número entero.");

            }
        }
    }


}
