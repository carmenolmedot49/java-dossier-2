/*
* Desarrollo de un programa en Java que recibe tres nombres mediante Scanner,
*  extrae y transforma determinados caracteres
*  genera una cadena final concatenada con guiones bajos.
* */

import java.util.Scanner;

public class ProgramaManejoDeNombres {
    public static void main(String[] args) {

        // Emtrada Scanner

        Scanner scanner = new Scanner(System.in);


        // Recepción de datos

        System.out.println("Introduce el primer nombre: ");
        String nombre1 = scanner.nextLine();

        System.out.println("Introduce el segundo nombre: ");
        String nombre2 = scanner.nextLine();;

        System.out.println("Introduce el último nombre: ");
        String nombre3 = scanner.nextLine();;


        // En estas variables saco la segunda letra

        String nombre1caracter = String.valueOf(nombre1.charAt(1));
        String nombre2caracter = String.valueOf(nombre2.charAt(1));
        String nombre3caracter = String.valueOf(nombre3.charAt(1));

        // En estas variables convierto la segunda letra a mayúscula

        String nombre1mayus = nombre1caracter.toUpperCase();
        String nombre2mayus = nombre2caracter.toUpperCase();
        String nombre3mayus = nombre3caracter.toUpperCase();

        System.out.println("El segundo caracter de cada nombre es: " + nombre1mayus + ", " + nombre2mayus + " y " + nombre3mayus + ".");


        // Saco ahora los dos últimos de cada nombre

        String nombre1ultimos = nombre1.substring(nombre1.length()-2);
        String nombre2ultimos = nombre2.substring(nombre2.length()-2);
        String nombre3ultimos = nombre3.substring(nombre3.length()-2);

        // Por si acaso, especificamos que sean minúsculas

        String nombre1minus = nombre1ultimos.toLowerCase();
        String nombre2minus = nombre2ultimos.toLowerCase();
        String nombre3minus = nombre3ultimos.toLowerCase();

        System.out.println("Los últimos caracteres de cada nombre son: " + nombre1minus + ", " + nombre2minus + " y " + nombre3minus + ".");


        // Se concatena con la segunda letra en mayúscula

        String resultado1 = nombre1mayus.concat(".").concat(nombre1minus);
        String resultado2 = nombre2mayus.concat(".").concat(nombre2minus);
        String resultado3 = nombre3mayus.concat(".").concat(nombre3minus);

        System.out.println("Nombres modificados (segunda letra en mayúscula y dos últimas en minúscula): " +
                resultado1 + ", " + resultado2 + " y " + resultado3 + ".");


        // Concatenación de los tres resultados

        String resultadoFinal = resultado1.concat("_").concat(resultado2).concat("_").concat(resultado3);

        System.out.println("Resultado final de esta práctica: " + resultadoFinal);

        // Cierre de scanner

        scanner.close();

    }
}

/*
* Comentario final:
* Se podría haber simplificado el desarrollo del código uniendo la extracción de caracteres con la conversión a mayúsculas y minúsculas.
* Sin embargo, para que se reflejara de manera clara cada paso he preferido hacerlo de esta manera.
* */