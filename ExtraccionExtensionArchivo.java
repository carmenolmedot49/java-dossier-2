public class ExtraccionExtensionArchivo {
    public static void main(String[] args) {

        // Para obtener la extensión, en este caso ".jpeg",

            // Opción 1: podemos utilizar length(), lastIndexOf() y substring().

        System.out.println("CON LENGTH, INDEX Y LASTINDEXOF");

        // Creación de la variable:
        String archivo = "alguna_imagen.jpeg";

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


            // Opción 2: podemos usar un array y un bucle for

        System.out.println("");
        System.out.println("CON ARRAY Y BUCLE FOR");

        // Creación de la variable
        String archivo2 = "segundo_archivo.txt";

        // Se divide el String cada vez que se encuentra un punto y se guardan los fragmentos en un array de tipo String
        String[] archivo2Arr = archivo.split("\\."); // Si no ponemos las dos barras, no lo coge

        // Se obtiene la cantidad de elementos que tiene el Array
        int largo = archivo2Arr.length;

        // Se recorre el Array con un bucle for
        for (int i = 0; i < largo; i++) {
            System.out.println(archivo2Arr[i]);
        }

        // Obtenemos el último elemento del Array que contiene la extensión
        System.out.println("extensión = " + archivo2Arr[largo - 1]);
    }
}
