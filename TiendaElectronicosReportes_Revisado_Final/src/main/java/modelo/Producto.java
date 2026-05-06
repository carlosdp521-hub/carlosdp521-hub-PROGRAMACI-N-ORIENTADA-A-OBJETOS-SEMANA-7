package modelo;

public class Producto {

    private int id;
    private String codigo;
    private String descripcion;
    private int cantidad;
    private double precio;
    private String ubicacion;
    private int proveedorId;

    public Producto(String codigo, String descripcion, int cantidad, double precio, String ubicacion, int proveedorId) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.precio = precio;
        this.ubicacion = ubicacion;
        this.proveedorId = proveedorId;
    }

    public int getId() { return id; }
    public String getCodigo() { return codigo; }
    public String getDescripcion() { return descripcion; }
    public int getCantidad() { return cantidad; }
    public double getPrecio() { return precio; }
    public String getUbicacion() { return ubicacion; }
    public int getProveedorId() { return proveedorId; }

    public void setId(int id) { this.id = id; }
}
