import java.util.Scanner;

public class SolicitudPIN {
    public static void main(String[] args) {

        // Entrada scanner

        Scanner scanner = new Scanner(System.in);


        // Guardar contraseña secreta o PIN numérico

        int pinCorrecto = 3409;
        int pinIntroducido = -1;
        int intentos = 0;

        while (pinIntroducido != pinCorrecto) {

            // Solicitud de pin

            System.out.println("Introduce el PIN: ");
            pinIntroducido = scanner.nextInt();
            intentos++;

            // Si el PIN no es correcto tiene que intentarlo de nuevo hasta que acierte

            if (pinIntroducido != pinCorrecto) {
                System.out.println("¡Ups! PIN incorrecto, intentálo de nuevo...");
            } else {
                System.out.println("¡PIN correcto! Acceso concedido. Intentos: " + intentos);
            }

        }

        // Salida scanner

        scanner.close();
    }
}
