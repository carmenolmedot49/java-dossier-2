import javax.swing.*;

public class ConversorSistemasNumericosVentana {
    public static void main(String[] args) {

        try {
             // Entrada de datos
             String numeroStr = JOptionPane.showInputDialog(null, "Ingresa un número entero");

             // Comprobar si cancela la ventana, para que si cancela no se abra otra vez la ventana
            if (numeroStr == null) {
                return;
            }

             // Conversión de String a int
             int numeroDecimal = Integer.parseInt(numeroStr);

             // Número decimal
             System.out.println("Número decimal: " + numeroDecimal);

             // Número binario
             String numeroBinario = Integer.toBinaryString(numeroDecimal);
             System.out.println("El número binario de " + numeroDecimal + " es " + numeroBinario);

             // Número octal
             String numeroOctal = Integer.toOctalString(numeroDecimal);
             System.out.println("El número octal de " + numeroDecimal + " es " + numeroOctal);

             // Número hexadecimal
             String numeroHexadecimal = Integer.toHexString(numeroDecimal);
             System.out.println("El número hexadecimal de " + numeroDecimal + " es " + numeroHexadecimal);


             // Mensaje
             String mensaje = "El número binario de " + numeroDecimal + " es " + numeroBinario;
             mensaje = mensaje + "\nEl número octal de " + numeroDecimal + " es " + numeroOctal;
             mensaje += "\nEl número hexadecimal de " + numeroDecimal + " es " + numeroHexadecimal; // += es lo mismo que mensaje +
             JOptionPane.showMessageDialog(null, mensaje);



        }  catch (NumberFormatException e){

            JOptionPane.showMessageDialog(null, "Error. Debe ingresar un número entero.");
            main(args);
            return;

        }
    }
}

/*
* JOptionPane.showMessageDialog(null, "Error. Debe ingresar un número entero.");
* DESGLOSADO:
* - JOptionPane: clase de Java que permite crear ventanas emergentes
* - showMessageDialog(): método que muestra una ventana con un mensaje.
* - null: indica que la ventana no depende de ningún componente padre concreto y se muestra centrada en la pantalla.
* - "Error. Debe ingresar un número entero.": texto que aparecerá en la ventana.
*  */