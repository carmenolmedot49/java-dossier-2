/*
* Hacer un programa que muestre los resultados de la combinación de lotería primitiva,
ordenados de menor a mayor.
*/

public class Primitiva { // Declaramos la clase Primitiva

    public static void main(String[] args) { // Método principal desde el que se ejecuta el programa

        int generados = 0; // Contador de números únicos que hemos generado
        int[] nums = new int[6]; // Creamos un array que almacenará los 6 números
        int n; // Variable donde guardaremos cada número aleatorio generado

        do { // Comenzamos un bucle que se ejecutará al menos una vez

            n = (int) (Math.random() * 49 + 1); // Generamos un número entero aleatorio entre 1 y 49

            if (!repetido(n, nums, generados)) { // Comprobamos que el número no esté repetido

                nums[generados] = n; // Guardamos el número en la posición correspondiente del array
                generados++; // Aumentamos el contador porque hemos guardado un número nuevo

            }

        } while (generados < 6); // Repetimos el bucle hasta conseguir 6 números diferentes

        ordenar(nums); // Llamamos al método que ordena los números de menor a mayor
        mostrar(nums); // Llamamos al método que muestra los números por pantalla
    }

    private static boolean repetido(int n, int[] nums, int generados) {
        // Método que comprueba si el número generado ya existe en el array
        // Es static porque lo llamamos desde el método main

        boolean res = false; // Suponemos inicialmente que el número no está repetido

        for (int i = 0; i < generados; i++) { // Recorremos las posiciones que ya contienen números

            if (n == nums[i]) { // Comprobamos si el número generado coincide con alguno del array

                res = true; // Si coincide, indicamos que está repetido
                break; // Salimos del bucle porque ya hemos encontrado una coincidencia

            }
        }

        return res; // Devolvemos true si está repetido o false si no lo está
    }

    private static void ordenar(int[] nums) {
        // Método que ordena los números del array de menor a mayor

        int aux; // Variable auxiliar que utilizamos para intercambiar dos números

        for (int i = 0; i < nums.length; i++) { // Recorremos todas las posiciones del array

            for (int k = i + 1; k < nums.length; k++) { // Comparamos cada posición con las siguientes

                if (nums[k] < nums[i]) { // Si el número posterior es menor que el actual

                    aux = nums[i]; // Guardamos temporalmente el número actual
                    nums[i] = nums[k]; // Colocamos el número menor en la posición actual
                    nums[k] = aux; // Colocamos el número que guardamos en la otra posición

                }
            }
        }
    }

    private static void mostrar(int[] nums) {
        // Método que muestra por pantalla los números del array

        for (int num : nums) { // Recorremos el array obteniendo cada número individualmente

            System.out.print(num + ", "); // Imprimimos el número seguido de una coma

        }
    }
}
