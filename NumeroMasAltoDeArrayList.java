import java.util.ArrayList;

public class NumeroMasAltoDeArrayList {
    public static void main(String[] args) {

        // ArrayList
        ArrayList<Integer> numeros= new ArrayList<>();

        // Añadir los númeos

        numeros.add(1);
        numeros.add(2);
        numeros.add(3);
        numeros.add(4);

        //Bucle for para recorrer el array y condición if para sacar el máximo del array

        int max = 0;

        for (int i = 0; i < numeros.size(); i++) {

            if (numeros.get(i) > max) {
                max = numeros.get(i);
            }

        }

        //Se imprime por consola el resultado, en este caso será 'Número máximo del array: 4'

        System.out.println("Número máximo del array: " + max);

    }
}
