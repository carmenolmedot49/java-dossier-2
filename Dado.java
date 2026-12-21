import java.util.Arrays;

public class Dado {

    public double[] generate() {

        int tiradas = 100000;

        // Aquí se guardan los porcentajes obtenidos de cada cara

        double[] results = new double[6];

        // Aquí guardaremos los contadores de las veces que aparece cada cara

        int[] values = new int[6];

        // Bucle para generar tantos números aleatorios como indicamos en "tiradas"

        for (int i = 0; i < tiradas; i++) {
            int dado = (int) (Math.random() * (6 - 1 + 1) + 1);
            values[dado-1]++; // Por cada valor obtenido entre 1 y 6, incrementamos la posición del array asociada a esa cara

        // ¿Por qué dado - 1?
            // Porque el dado genera números del 1 al 6, pero los arrays utilizan posiciones del 0 al 5.
            // ++ incrementa en uno el contador de esa posición
        }

        // Bucle para recorrer el array de resultados e ir calculando el porcentaje de veces que ha salido cada cara

        for (int i = 0; i < results.length; i++) {
            results[i] = values[i]*100.0 / tiradas;
        }

            // - values[i]: recuperamos cuántas veces ha aparecido esa cara.
            //- * 100.0: multiplicamos por 100 para obtener el porcentaje y conservar los decimales.
            //- / tiradas: dividimos entre el total de lanzamientos.
            //- results[i]: guardamos el porcentaje calculado en el segundo array.

        return results; // Devolvemos los resultados
    }

    public static void main(String[] args) {

        // Se crea el objeto: clase nombredelaclase = new objeto()
        Dado dado = new Dado();

        // Array con resultados y llamamiento al metodo
            // Indicamos que vamos a guardar un array con decimales con el nombre de 'resultados'
            // LLamamos al metodo generate() a través del objeto dado
        double[] resultados = dado.generate();

        // Imprimimos resultado transformando el array a cadena de texto
        System.out.println("Resultados: " + Arrays.toString(resultados));
    }

}