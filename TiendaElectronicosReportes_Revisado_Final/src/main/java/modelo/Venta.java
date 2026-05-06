package modelo;

import java.time.LocalDate;

public class Venta {

    private LocalDate fecha;
    private int clienteId;
    private int productoId;
    private int cantidad;
    private String tipoCompra;
    private double descuento;
    private double total;

    public Venta(int clienteId, int productoId, int cantidad, String tipoCompra, double precioUnitario) {
        this.fecha = LocalDate.now();
        this.clienteId = clienteId;
        this.productoId = productoId;
        this.cantidad = cantidad;
        this.tipoCompra = tipoCompra;

        double subtotal = precioUnitario * cantidad;
        this.descuento = calcularDescuento(subtotal, tipoCompra, cantidad);
        this.total = subtotal - descuento;
    }

    private double calcularDescuento(double subtotal, String tipoCompra, int cantidad) {
        if ("En línea".equalsIgnoreCase(tipoCompra) && cantidad > 1) {
            return subtotal * 0.15;
        }
        return 0;
    }

    public LocalDate getFecha() { return fecha; }
    public int getClienteId() { return clienteId; }
    public int getProductoId() { return productoId; }
    public int getCantidad() { return cantidad; }
    public String getTipoCompra() { return tipoCompra; }
    public double getDescuento() { return descuento; }
    public double getTotal() { return total; }
}
