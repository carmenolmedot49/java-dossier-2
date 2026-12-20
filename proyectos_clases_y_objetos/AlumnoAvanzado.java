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
        System.out.println("El alumno " + nombre + " ha sacado un " + nota + ".");
    }


        // estaAprobado() -- booleano

    boolean estaAprobado() {
        return nota >= 5 && nota <= 10;
    }




    public static void main(String[] args) {

        // Entrada scanner

        Scanner scanner = new Scanner(System.in);


        // Obtención de información

            // Alumno 1

        String nombre1 = leerNombre(scanner, "Introduce el primer alumno: ");

        int nota1 = leerNota(scanner, "Introduce la nota sin decimales: ");

        AlumnoAvanzado a1 = new AlumnoAvanzado(nombre1, nota1); // Construimos el objeto a partir de nombre1 y nota1 obtenidos en el scanner


            // Alumno 2

        String nombre2 = leerNombre(scanner, "Introduce el segundo alumno: ");

        int nota2 = leerNota(scanner, "Introduce la nota sin decimales: ");

        AlumnoAvanzado a2 = new AlumnoAvanzado(nombre2, nota2);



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

    // Que la nota no sea un número decimal

    static int leerNota (Scanner scanner, String mensaje) {
        while (true) {
            System.out.println(mensaje);
            try {
                int numero = scanner.nextInt();
                scanner.nextLine();
                    if (numero >= 0 && numero <= 10) {
                        return numero;
                    } else {
                        System.out.println("Entrada nó valida. Introduce un número entre 0 y 10.");
                    }
            } catch (InputMismatchException e) {
                System.out.println("Entrada no válida, introduce un número entero.");
                scanner.nextLine();

            }
        }
    }


    // Que en el nombre se ponga un String y no otra cosa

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
}
