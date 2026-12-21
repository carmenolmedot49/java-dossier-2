
package AgendaContactos;

import java.util.HashMap;
import java.util.Collection;

public class GestionContactos {

    HashMap<String, Contactos> agenda; // Los valores del HashMap serán objetos Contactos.

    // Constructor
    public GestionContactos() {
        agenda = new HashMap<>();
    }

    // Método agregar()
    public boolean agregar(String nombre, int edad, String email) {

        if (!agenda.containsKey(email)) {
            Contactos contacto = new Contactos(nombre, email, edad);
            agenda.put(email, contacto);
            return true;
        } else {
            return false;
        }
    }

    // Método buscar()
    public Contactos buscar(String email) {
        Contactos contacto = null;

        if (agenda.containsKey(email)) {
            contacto = agenda.get(email);
        }

        return contacto;
    }

    // Método recuperarContactos()
    public Contactos[] recuperarContactos() {

        Contactos[] existentes = new Contactos[agenda.size()];
        int i = 0;

        Collection<Contactos> valores = agenda.values();

        for (Contactos contacto : valores) {
            existentes[i] = contacto;
            i++;
        }

        return existentes;
    }

    // Método eliminar()
    public boolean eliminar(String email) {

        if (agenda.containsKey(email)) {
            agenda.remove(email);
            return true;
        } else {
            return false;
        }
    }
}
