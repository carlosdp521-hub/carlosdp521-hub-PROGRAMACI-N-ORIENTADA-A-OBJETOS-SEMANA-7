package reportes;

import conexion.ConexionBD;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.Date;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class ReporteVentasDiarias {

    private ReporteVentasDiarias() {
    }

    public static void generarReporte(LocalDate fechaReporte) {
        try (Connection con = ConexionBD.conectar();
             InputStream reporteStream = ReporteVentasDiarias.class.getResourceAsStream("/reportes/ventas_diarias.jrxml")) {

            if (reporteStream == null) {
                throw new IllegalStateException("No se encontró el archivo /reportes/ventas_diarias.jrxml");
            }

            Map<String, Object> parametros = new HashMap<>();
            parametros.put("fechaReporte", Date.valueOf(fechaReporte));

            JasperReport reporteCompilado = JasperCompileManager.compileReport(reporteStream);
            JasperPrint reporteLleno = JasperFillManager.fillReport(reporteCompilado, parametros, con);
            JasperViewer.viewReport(reporteLleno, false);

        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(null,
                    "Error al generar el reporte de ventas diarias:\n" + e.getMessage(),
                    "Error de reporte",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }
}
