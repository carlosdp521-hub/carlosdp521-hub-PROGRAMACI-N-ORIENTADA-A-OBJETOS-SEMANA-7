package vista;

import dao.ClienteDAO;
import dao.ProductoDAO;
import dao.ProveedorDAO;
import dao.VentaDAO;
import modelo.Cliente;
import modelo.Producto;
import modelo.Proveedor;
import modelo.Venta;
import reportes.ReporteInventario;
import reportes.ReporteVentasDiarias;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class MenuPrincipal extends JFrame {

    public MenuPrincipal() {
        setTitle("Sistema de Inventario y Reportes - Tienda de Electrónicos");
        setSize(850, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Proveedores", panelProveedores());
        tabs.addTab("Productos", panelProductos());
        tabs.addTab("Clientes", panelClientes());
        tabs.addTab("Ventas", panelVentas());
        tabs.addTab("Reportes", panelReportes());

        add(tabs);
    }

    private JPanel panelProveedores() {
        JPanel panel = crearPanelFormulario(6, 2);

        JTextField txtCodigo = new JTextField();
        JTextField txtNombre = new JTextField();
        JTextField txtDireccion = new JTextField();
        JTextField txtCorreo = new JTextField();
        JTextField txtTelefono = new JTextField();
        JButton btnGuardar = new JButton("Registrar proveedor");

        panel.add(new JLabel("Código:"));
        panel.add(txtCodigo);
        panel.add(new JLabel("Nombre:"));
        panel.add(txtNombre);
        panel.add(new JLabel("Dirección:"));
        panel.add(txtDireccion);
        panel.add(new JLabel("Correo:"));
        panel.add(txtCorreo);
        panel.add(new JLabel("Teléfono:"));
        panel.add(txtTelefono);
        panel.add(new JLabel(""));
        panel.add(btnGuardar);

        btnGuardar.addActionListener(e -> {
            Proveedor proveedor = new Proveedor(
                    txtCodigo.getText().trim(),
                    txtNombre.getText().trim(),
                    txtDireccion.getText().trim(),
                    txtCorreo.getText().trim(),
                    txtTelefono.getText().trim()
            );

            boolean registrado = new ProveedorDAO().registrarProveedor(proveedor);
            mostrarMensaje(registrado, "Proveedor registrado correctamente.", "No se pudo registrar el proveedor.");
        });

        return panel;
    }

    private JPanel panelProductos() {
        JPanel panel = crearPanelFormulario(7, 2);

        JTextField txtCodigo = new JTextField();
        JTextField txtDescripcion = new JTextField();
        JTextField txtCantidad = new JTextField();
        JTextField txtPrecio = new JTextField();
        JTextField txtUbicacion = new JTextField();
        JTextField txtProveedorId = new JTextField();
        JButton btnGuardar = new JButton("Registrar producto");

        panel.add(new JLabel("Código:"));
        panel.add(txtCodigo);
        panel.add(new JLabel("Descripción:"));
        panel.add(txtDescripcion);
        panel.add(new JLabel("Cantidad:"));
        panel.add(txtCantidad);
        panel.add(new JLabel("Precio:"));
        panel.add(txtPrecio);
        panel.add(new JLabel("Ubicación:"));
        panel.add(txtUbicacion);
        panel.add(new JLabel("ID Proveedor:"));
        panel.add(txtProveedorId);
        panel.add(new JLabel(""));
        panel.add(btnGuardar);

        btnGuardar.addActionListener(e -> {
            try {
                Producto producto = new Producto(
                        txtCodigo.getText().trim(),
                        txtDescripcion.getText().trim(),
                        Integer.parseInt(txtCantidad.getText().trim()),
                        Double.parseDouble(txtPrecio.getText().trim()),
                        txtUbicacion.getText().trim(),
                        Integer.parseInt(txtProveedorId.getText().trim())
                );

                boolean registrado = new ProductoDAO().registrarProducto(producto);
                mostrarMensaje(registrado, "Producto registrado correctamente.", "No se pudo registrar el producto.");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Cantidad, precio e ID proveedor deben ser numéricos.");
            }
        });

        return panel;
    }

    private JPanel panelClientes() {
        JPanel panel = crearPanelFormulario(4, 2);

        JTextField txtNombre = new JTextField();
        JTextField txtDireccion = new JTextField();
        JTextField txtTelefono = new JTextField();
        JButton btnGuardar = new JButton("Registrar cliente");

        panel.add(new JLabel("Nombre:"));
        panel.add(txtNombre);
        panel.add(new JLabel("Dirección:"));
        panel.add(txtDireccion);
        panel.add(new JLabel("Teléfono:"));
        panel.add(txtTelefono);
        panel.add(new JLabel(""));
        panel.add(btnGuardar);

        btnGuardar.addActionListener(e -> {
            Cliente cliente = new Cliente(
                    txtNombre.getText().trim(),
                    txtDireccion.getText().trim(),
                    txtTelefono.getText().trim()
            );

            boolean registrado = new ClienteDAO().registrarCliente(cliente);
            mostrarMensaje(registrado, "Cliente registrado correctamente.", "No se pudo registrar el cliente.");
        });

        return panel;
    }

    private JPanel panelVentas() {
        JPanel panel = crearPanelFormulario(5, 2);

        JTextField txtClienteId = new JTextField();
        JTextField txtProductoId = new JTextField();
        JTextField txtCantidad = new JTextField();
        JComboBox<String> cmbTipoCompra = new JComboBox<>(new String[]{"Tienda", "En línea"});
        JButton btnRegistrar = new JButton("Registrar venta");

        panel.add(new JLabel("ID Cliente:"));
        panel.add(txtClienteId);
        panel.add(new JLabel("ID Producto:"));
        panel.add(txtProductoId);
        panel.add(new JLabel("Cantidad:"));
        panel.add(txtCantidad);
        panel.add(new JLabel("Tipo de compra:"));
        panel.add(cmbTipoCompra);
        panel.add(new JLabel(""));
        panel.add(btnRegistrar);

        btnRegistrar.addActionListener(e -> {
            try {
                int clienteId = Integer.parseInt(txtClienteId.getText().trim());
                int productoId = Integer.parseInt(txtProductoId.getText().trim());
                int cantidad = Integer.parseInt(txtCantidad.getText().trim());
                String tipoCompra = cmbTipoCompra.getSelectedItem().toString();
                double precioUnitario = new ProductoDAO().obtenerPrecioPorId(productoId);

                Venta venta = new Venta(clienteId, productoId, cantidad, tipoCompra, precioUnitario);
                boolean registrada = new VentaDAO().registrarVenta(venta);

                if (registrada) {
                    JOptionPane.showMessageDialog(this,
                            "Venta registrada correctamente.\n"
                                    + "Descuento aplicado: $" + String.format("%,.0f", venta.getDescuento()) + "\n"
                                    + "Total venta: $" + String.format("%,.0f", venta.getTotal()));
                } else {
                    JOptionPane.showMessageDialog(this, "No se pudo registrar la venta. Revise cliente, producto o stock.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID cliente, ID producto y cantidad deben ser numéricos.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error al registrar venta: " + ex.getMessage());
            }
        });

        return panel;
    }

    private JPanel panelReportes() {
        JPanel panel = crearPanelFormulario(3, 1);

        JButton btnInventario = new JButton("Generar reporte de inventario");
        JButton btnVentas = new JButton("Generar reporte de ventas diarias");

        btnInventario.addActionListener(e -> ReporteInventario.generarReporte());

        btnVentas.addActionListener(e -> {
            String fecha = JOptionPane.showInputDialog(this, "Ingrese la fecha en formato YYYY-MM-DD:", LocalDate.now());
            if (fecha != null && !fecha.trim().isEmpty()) {
                try {
                    ReporteVentasDiarias.generarReporte(LocalDate.parse(fecha.trim()));
                } catch (DateTimeParseException ex) {
                    JOptionPane.showMessageDialog(this, "Formato de fecha inválido. Ejemplo correcto: 2026-05-05");
                }
            }
        });

        panel.add(new JLabel("Seleccione el reporte que desea generar:", SwingConstants.CENTER));
        panel.add(btnInventario);
        panel.add(btnVentas);

        return panel;
    }

    private JPanel crearPanelFormulario(int filas, int columnas) {
        JPanel panel = new JPanel(new GridLayout(filas, columnas, 12, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 35, 30, 35));
        return panel;
    }

    private void mostrarMensaje(boolean correcto, String mensajeOk, String mensajeError) {
        JOptionPane.showMessageDialog(this, correcto ? mensajeOk : mensajeError);
    }
}
