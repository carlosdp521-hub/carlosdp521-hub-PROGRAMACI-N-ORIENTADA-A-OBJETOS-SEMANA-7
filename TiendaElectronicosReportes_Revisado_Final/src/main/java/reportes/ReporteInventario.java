package reportes;

import conexion.ConexionBD;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;

import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;

public class ReporteInventario {

    private ReporteInventario() {
    }

    public static void generarReporte() {
        try (Connection con = ConexionBD.conectar();
             InputStream reporteStream = ReporteInventario.class.getResourceAsStream("/reportes/inventario.jrxml")) {

            if (reporteStream == null) {
                throw new IllegalStateException("No se encontró el archivo /reportes/inventario.jrxml");
            }

            Map<String, Object> parametros = new HashMap<>();
            JasperReport reporteCompilado = JasperCompileManager.compileReport(reporteStream);
            JasperPrint reporteLleno = JasperFillManager.fillReport(reporteCompilado, parametros, con);
            JasperViewer.viewReport(reporteLleno, false);

        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(null,
                    "Error al generar el reporte de inventario:\n" + e.getMessage(),
                    "Error de reporte",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }
}
