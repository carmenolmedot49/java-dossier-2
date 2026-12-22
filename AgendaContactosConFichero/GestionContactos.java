
package AgendaContactosConFichero;

import AgendaContactos.Contactos;

import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintStream;
import java.io.File;
import java.util.ArrayList;


public class GestionContactos {

    // Ruta ficheros

    String ruta = "c:\\temporal\\contactos.txt";








    // Metodo agregar()

    public boolean agregar(String nombre, int edad, String email) {

        // Si no existe, se añade
        if (buscar(email) == null) { // Si email está null, se añade

            Contactos contacto = new Contactos(nombre, email, edad); // Creamos el objeto

            // Comprobamos si el fichero existe o está vacío para escribir la cabecera.
            boolean ficheroVacio = !new File(ruta).exists() || new File(ruta).length() == 0;

            try (FileOutputStream fos = new FileOutputStream(ruta, true);
                 PrintStream salida = new PrintStream(fos)) {

                if (ficheroVacio) {
                    salida.println("nombre" + "|" + "edad" + "|" + "email");
                }

                // Guardamos los datos del contacto en el fichero.
                salida.println(contacto.getNombre() + "|" +
                        contacto.getEdad() + "|" +
                        contacto.getEmail());

            } catch (IOException ex) {

                ex.printStackTrace();
                return false;

            }

            return true;

        } else {

            return false;
        }
    }






    // Metodo buscar()

    public Contactos buscar(String email) {

        Contactos contacto = null; // Creamos una variable 'contacto' y la inicializamos en null, porque aun no sabemos si el contacto existe.

        // Comprobamos si existe el fichero antes de intentar leerlo.
        if (!new File(ruta).exists()) {
            return null;
        }

        // Utilizamos try-with-resources para leer el contenido de un fichero.
        // BufferedReader permite leer el archivo línea por línea y se cierra automáticamente al terminar.

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {

            String linea;

            // Leemos el fichero mientras queden líneas disponibles.
            // readLine() devuelve null cuando llegamos al final del fichero.
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split("[|]"); // Dividimos cada línea del fichero en un array de String utilizando el separador indicado.

                // Cómo saber si hemos encontrado el recorrido

                if (datos[0].equals("nombre")) {
                    continue;
                }

                if (datos[2].equals(email)) {
                    contacto = new Contactos(datos[0], datos[2], Integer.parseInt(datos[1]));
                    break;
                }

                // Creamos un nuevo objeto Contactos utilizando los datos recuperados del fichero:
                // datos[0] es el nombre, datos[2] es el email y datos[1] es la edad (convertida de String a int).
                // Se ha utilizado el índice con la posición
            }

        } catch (IOException ex) {

            // Capturamos posibles errores durante la apertura o lectura del fichero.
            ex.printStackTrace();
        }

        // Devuelve el contacto encontrado, y si no, null
        return contacto;
    }












    // Metodo recuperarContactos()

    public Contactos[] recuperarContactos() {

        // Creamos un ArrayList vacío para almacenar todos los contactos recuperados.
        ArrayList<Contactos> contactos = new ArrayList<>();

        // Comprobamos si existe el fichero.
        if (!new File(ruta).exists()) {
            return new Contactos[0];
        }

        // Utilizamos try-with-resources para abrir y leer el fichero.
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {

            String linea;

            // Leemos el fichero línea por línea mientras haya contenido.
            while ((linea = br.readLine()) != null) {

                // Dividimos cada línea en un array utilizando | como separador.
                String[] datos = linea.split("[|]");

                // Comprobamos que no sea la cabecera del fichero.
                if (datos[0].equals("nombre")) {
                    continue;
                }

                // Creamos un objeto Contactos con los datos recuperados.
                Contactos contacto = new Contactos(
                        datos[0],                  // Nombre
                        datos[2],                  // Email
                        Integer.parseInt(datos[1]) // Edad (convertimos String a int)
                );

                // Añadimos el contacto al ArrayList.
                contactos.add(contacto);
            }

        } catch (IOException ex) {

            // Capturamos posibles errores durante la lectura del fichero.
            ex.printStackTrace();
        }

        // Convertimos el ArrayList en un array de objetos Contactos y lo devolvemos.
        return contactos.toArray(new Contactos[0]);
    }








    // Metodo eliminar()

    public boolean eliminar(String email) {

        // Recuperamos todos los contactos guardados en el fichero.
        Contactos[] contactos = recuperarContactos();

        // Creamos un ArrayList para almacenar los contactos que queremos conservar.
        ArrayList<Contactos> contactosRestantes = new ArrayList<>();

        // Variable para comprobar si hemos encontrado el contacto.
        boolean encontrado = false;

        // Recorremos todos los contactos recuperados.
        for (Contactos contacto : contactos) {

            // Comprobamos si el email del contacto coincide con el que queremos eliminar.
            if (contacto.getEmail().equals(email)) {

                // Indicamos que hemos encontrado el contacto.
                encontrado = true;

            } else {

                // Si no coincide, conservamos el contacto en el ArrayList.
                contactosRestantes.add(contacto);
            }
        }

        // Si no hemos encontrado el contacto, no modificamos el fichero.
        if (!encontrado) {
            return false;
        }

        // Sobrescribimos el fichero con los contactos que queremos conservar.
        try (PrintStream salida = new PrintStream(ruta)) {

            // Escribimos de nuevo la cabecera.
            salida.println("nombre|edad|email");

            // Recorremos los contactos restantes para guardarlos en el fichero.
            for (Contactos contacto : contactosRestantes) {

                salida.println(contacto.getNombre() + "|" +
                        contacto.getEdad() + "|" +
                        contacto.getEmail());
            }

        } catch (IOException ex) {

            // Capturamos posibles errores al escribir en el fichero.
            ex.printStackTrace();
            return false;
        }

        // Devolvemos true porque hemos eliminado el contacto correctamente.
        return true;
    }

}
