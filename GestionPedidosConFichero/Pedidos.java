package GestionPedidosConFichero;

import java.time.LocalDate;

public class Pedidos {

    private String producto;
    private double precioUnitario;
    private int unidades;
    private LocalDate fecha;

    public Pedidos(String producto, double precioUnitario, int unidades, LocalDate fecha) {
        this.producto = producto;
        this.precioUnitario = precioUnitario;
        this.unidades = unidades;
        this.fecha = fecha;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public String getProducto() {
        return producto;
    }

    public int getUnidades() {
        return unidades;
    }

    public LocalDate getFecha() {
        return fecha;
    }
}
