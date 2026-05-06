package modelo;

public class Proveedor {

    private int id;
    private String codigo;
    private String nombre;
    private String direccion;
    private String correo;
    private String telefono;

    public Proveedor(String codigo, String nombre, String direccion, String correo, String telefono) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.direccion = direccion;
        this.correo = correo;
        this.telefono = telefono;
    }

    public int getId() { return id; }
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getDireccion() { return direccion; }
    public String getCorreo() { return correo; }
    public String getTelefono() { return telefono; }

    public void setId(int id) { this.id = id; }
}
