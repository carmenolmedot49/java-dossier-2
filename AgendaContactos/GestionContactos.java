package AgendaContactos;

import java.util.HashMap;
import java.util.Collection;


public class GestionContactos {
    HashMap<String, Contactos> agenda; // 'Contactos' indica que los valores del HashMap serán objetos de nuestra clase 'Contactos'.

    // Constructor de esta clase
    public GestionContactos() {
        agenda = new HashMap<>();
    }
        // Se ejecuta cuando creamos un objeto GestionContactos()
        // Inicializa el HashMap y a partir de aquí, tenemos una agenda vacía para almacenar contactos


    // Metodo agregar()

    public boolean agregar(String nombre, int edad, String email) {

        // Si no existe, se añade
        if (!agenda.containsKey(email)) { // Si el email no existe, entramos en el if
            Contactos contacto = new Contactos(nombre, email, edad); // Creamos el objeto
            agenda.put(email, contacto); // Añadimos el objeto al HashMap
            return true; // Si hemos añadido el contacto devuelve true...
        } else {
            return false; //... Si no hemos añadido nada porque ya existía devuelve false...
        }

    }



    // Metodo buscar()

    public Contactos buscar(String email) {
        Contactos contacto = null; // Creamos una variable 'contacto' y la inicializamos en null, porque aun no sabemos si el contacto existe.

        if (agenda.containsKey(email)) { // Comprobamos si existe el email en el HashMap
            contacto = agenda.get(email); // Si existe, recuperamos el objeto asociado a ese email mediante get().
        }

        // Devuelve el contacto encontrado, y si no, null
        return contacto;
    }






    // Metodo recuperarContactos()

    public Contactos[] recuperarContactos() { // Los [] Significan que el metodo devuelve un array de objetos Contactos, no un único contacto.

        // Crea un array con el tamaño de los contactos existentes
        Contactos[] existentes = new Contactos[agenda.size()];
            // Contactos[] existentes: declaramos un array de objetos Contactos, llamado 'existentes'.
            // new Contactos: creamos el array
            // agenda.size(): cuántos contactos hay en el array

        int i = 0; // Crea un contador que controlará la posición del array donde vamos a guardar cada contacto

        // Recupera todos los contactos almacenados en el HashMap
        Collection<Contactos> valores = agenda.values();
            // agenda.values(): obtenemos todos los valores del HashMap, en este caso, los objetos de 'Contactos'

        for (Contactos contacto : valores) {
            existentes[i] = contacto; // Se guarda cada objeto en el array
            i++; // Se incrementa el contador
        }
            // Bucle for-each: Por cada objeto de tipo Contactos que haya dentro de valores, guárdalo temporalmente en la variable contacto

        return existentes; // Se devuelve el array completo de contactos existentes




    }

    // Metodo eliminar()

    public boolean eliminar(String email) {

        if (agenda.containsKey(email)) {
            agenda.remove(email);
            return true;
        } else {
            return false;
        }
    }
}



