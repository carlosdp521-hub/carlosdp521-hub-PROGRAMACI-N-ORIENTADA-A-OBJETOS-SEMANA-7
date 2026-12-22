package dao;

import conexion.ConexionBD;
import modelo.Venta;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class VentaDAO {

    public boolean registrarVenta(Venta venta) {
        String validarStock = "SELECT cantidad FROM productos WHERE id = ? FOR UPDATE";
        String insertarVenta = "INSERT INTO ventas (fecha, cliente_id, producto_id, cantidad, tipo_compra, descuento, total) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        String actualizarStock = "UPDATE productos SET cantidad = cantidad - ? WHERE id = ? AND cantidad >= ?";

        if (venta == null || venta.getProductoId() <= 0 || venta.getCantidad() <= 0
                || venta.getClienteId() <= 0 || venta.getFecha() == null
                || !Double.isFinite(venta.getDescuento()) || venta.getDescuento() < 0
                || !Double.isFinite(venta.getTotal()) || venta.getTotal() < 0
                || venta.getTipoCompra() == null || venta.getTipoCompra().isBlank()) {
            return false;
        }

        Connection con = null;

        try {
            con = ConexionBD.conectar();
            con.setAutoCommit(false);

            validarStockDisponible(con, validarStock, venta);
            insertarVenta(con, insertarVenta, venta);
            actualizarStock(con, actualizarStock, venta);

            con.commit();
            return true;

        } catch (SQLException e) {
            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException rollbackError) {
                    System.err.println("Error al revertir la transacción: " + rollbackError.getMessage());
                }
            }
            System.err.println("Error al registrar venta: " + e.getMessage());
            return false;

        } finally {
            if (con != null) {
                try {
                    con.setAutoCommit(true);
                    con.close();
                } catch (SQLException e) {
                    System.err.println("Error al cerrar conexión: " + e.getMessage());
                }
            }
        }
    }

    private void validarStockDisponible(Connection con, String sql, Venta venta) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, venta.getProductoId());

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    throw new SQLException("El producto no existe.");
                }
                if (rs.getInt("cantidad") < venta.getCantidad()) {
                    throw new SQLException("Stock insuficiente para realizar la venta.");
                }
            }
        }
    }

    private void insertarVenta(Connection con, String sql, Venta venta) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(venta.getFecha()));
            ps.setInt(2, venta.getClienteId());
            ps.setInt(3, venta.getProductoId());
            ps.setInt(4, venta.getCantidad());
            ps.setString(5, venta.getTipoCompra());
            ps.setDouble(6, venta.getDescuento());
            ps.setDouble(7, venta.getTotal());
            ps.executeUpdate();
        }
    }

    private void actualizarStock(Connection con, String sql, Venta venta) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, venta.getCantidad());
            ps.setInt(2, venta.getProductoId());
            ps.setInt(3, venta.getCantidad());
            if (ps.executeUpdate() != 1) {
                throw new SQLException("No se pudo actualizar el stock; revisa la disponibilidad.");
            }
        }
    }
}
