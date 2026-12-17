public class ExtraccionExtensionArchivo {
    public static void main(String[] args) {

        String archivo = "alguna_imagen.jpeg";

        // Para obtener la extensión, en este caso ".jpeg",
        // podemos utilizar length(), lastIndexOf() y substring().

        // length()
        // Devuelve el número total de caracteres.
        System.out.println("Número de caracteres: " + archivo.length());

        // lastIndexOf()
        // Busca la posición del último punto.
        int posicionPunto = archivo.lastIndexOf(".");
        System.out.println("Posición del punto: " + posicionPunto);

        // substring()
        // Extrae la extensión desde la posición del último punto.
        System.out.println("Extensión: " + archivo.substring(posicionPunto));

    }
}
