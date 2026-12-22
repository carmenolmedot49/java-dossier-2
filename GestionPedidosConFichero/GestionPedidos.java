package GestionPedidosConFichero;


import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintStream;
import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;


public class GestionPedidos {

    // Ruta ficheros

    String ruta = "c:\\temporal\\pedidos.txt";


    // Metodo agregar()

    public boolean agregar(String producto, double precioUnitario, int unidades, LocalDate fecha) {

        // Si no existe, se añade
        if (buscar(producto) == null) {

            Pedidos pedidos = new Pedidos(producto, precioUnitario, unidades, fecha); // Creamos el objeto

            // Comprobamos si el fichero existe o está vacío para escribir la cabecera.
            boolean ficheroVacio = !new File(ruta).exists() || new File(ruta).length() == 0;

            try (FileOutputStream fos = new FileOutputStream(ruta, true);
                 PrintStream salida = new PrintStream(fos)) {

                if (ficheroVacio) {
                    salida.println("producto" + "|" + "precioUnitario" + "|" + "unidades" + "|" + "fecha");
                }

                // Guardamos los datos del contacto en el fichero.
                salida.println(pedidos.getProducto() + "|" +
                        pedidos.getPrecioUnitario() + "|" +
                        pedidos.getUnidades() + "|" +
                        pedidos.getFecha());

            } catch (IOException ex) {

                ex.printStackTrace();
                return false;

            }

            return true;

        } else {

            return false;
        }
    }


    // Metodo buscar()
    public Pedidos buscar(String producto) {

        Pedidos pedido = null;

        if (!new File(ruta).exists()) {
            return null;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split("[|]");

                // Comprobamos que no sea la cabecera del fichero.
                if (datos[0].equals("producto")) {
                    continue;
                }

                // Comprobamos si el producto coincide con el que buscamos.
                if (datos[0].equals(producto)) {

                    pedido = new Pedidos(
                            datos[0],
                            Double.parseDouble(datos[1]),
                            Integer.parseInt(datos[2]),
                            LocalDate.parse(datos[3])
                    );

                    break;
                }
            }

        } catch (IOException ex) {
            ex.printStackTrace();
        }

        return pedido;
    }


    // Metodo recuperarPedidos()

    public Pedidos[] recuperarPedidos() {

        // Creamos un ArrayList vacío para almacenar todos los contactos recuperados.
        ArrayList<Pedidos> pedidos = new ArrayList<>();

        // Comprobamos si existe el fichero.
        if (!new File(ruta).exists()) {
            return new Pedidos[0];
        }

        // Utilizamos try-with-resources para abrir y leer el fichero.
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {

            String linea;

            // Leemos el fichero línea por línea mientras haya contenido.
            while ((linea = br.readLine()) != null) {

                // Dividimos cada línea en un array utilizando | como separador.
                String[] datos = linea.split("[|]");

                // Comprobamos que no sea la cabecera del fichero.
                if (datos[0].equals("producto")) {
                    continue;
                }

                // Creamos un objeto Contactos con los datos recuperados.
                Pedidos pedido = new Pedidos(
                        datos[0],
                        Double.parseDouble(datos[1]),
                        Integer.parseInt(datos[2]),
                        LocalDate.parse(datos[3])
                );

                // Añadimos el contacto al ArrayList.
                pedidos.add(pedido);
            }

        } catch (IOException ex) {

            // Capturamos posibles errores durante la lectura del fichero.
            ex.printStackTrace();
        }

        // Convertimos el ArrayList en un array de objetos Contactos y lo devolvemos.
        return pedidos.toArray(new Pedidos[0]);
    }





    // Metodo pedidoMayor()

    public Pedidos pedidoMayor() {

        Pedidos[] pedidos = recuperarPedidos();

        if (pedidos.length == 0) {
            return null;
        }

        Pedidos mayor = pedidos[0];

        for (Pedidos pedido : pedidos) {

            if (pedido.getUnidades() > mayor.getUnidades()) {
                mayor = pedido;
            }
        }

        return mayor;
    }



    // Metodo totalFacturado()

    public double totalFacturado() {

        Pedidos[] pedidos = recuperarPedidos();

        double total = 0;

        for (Pedidos pedido : pedidos) {

            total += pedido.getPrecioUnitario() * pedido.getUnidades();
        }

        return total;
    }







    // Metodo pedidosEntreFechas()
    public Pedidos[] pedidosEntreFechas(LocalDate fechaInicio, LocalDate fechaFin) {

        // Recuperamos todos los pedidos del fichero.
        Pedidos[] pedidos = recuperarPedidos();

        // Creamos un ArrayList vacío para almacenar los pedidos encontrados.
        ArrayList<Pedidos> pedidosEncontrados = new ArrayList<>();

        // Recorremos todos los pedidos.
        for (Pedidos pedido : pedidos) {

            // Comprobamos si la fecha está dentro del intervalo indicado, incluyendo ambas fechas.
            if ((pedido.getFecha().isAfter(fechaInicio) || pedido.getFecha().isEqual(fechaInicio)) &&
                    (pedido.getFecha().isBefore(fechaFin) || pedido.getFecha().isEqual(fechaFin))) {

                // Añadimos el pedido al ArrayList.
                pedidosEncontrados.add(pedido);
            }
        }

        // Convertimos el ArrayList en un array de objetos Pedidos y lo devolvemos.
        return pedidosEncontrados.toArray(new Pedidos[0]);
    }


    

}
