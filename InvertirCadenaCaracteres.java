import java.util.Scanner;

public class InvertirCadenaCaracteres {

    public static void main(String[] args) {

        // Entrada scanner
        Scanner scanner = new Scanner(System.in);

        // Declaración de variables

        String cadena;
        StringBuilder sb = new StringBuilder("");

        // Solicitud de información

        System.out.println("Introduce una cadena de texto: ");
        cadena = scanner.nextLine();


        // Bucle para recorrer cadena y darle la vuelta

        for (int i = cadena.length()-1; i>=0; i--){
            sb.append(cadena.charAt(i));

        }
        // int i = cadena.length()-1 --> Comienza en la posición del último caracter
        // i>=0: i-- --> Vamos a ir decrementando en vez de incrementar

        System.out.println(sb.toString());

        // Salida scanner

        scanner.close();
    }

}
