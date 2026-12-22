package AgendaContactosConFichero;

public class Contactos {

    private String nombre;
    private String email;
    private int edad;

    public Contactos(String nombre, String email, int edad) {
        this.nombre = nombre;
        this.email = email;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public int getEdad() {
        return edad;
    }
}
