package proyectos_clases_y_objetos;

public class Alumno {

    // Atributos -- datos que guardamos

    String nombre;
    int nota;


    // Constructor con 'this' -- se llama como la clase, no lleva void porque si lo llevase, Java lo interpretaría como un metodo normal, no como un constructor

    public Alumno (String nombre, int nota) {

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

        Alumno a1 = new Alumno("Carmen", 9);
        Alumno a2 = new Alumno("Iván", 8);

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



    }

}
