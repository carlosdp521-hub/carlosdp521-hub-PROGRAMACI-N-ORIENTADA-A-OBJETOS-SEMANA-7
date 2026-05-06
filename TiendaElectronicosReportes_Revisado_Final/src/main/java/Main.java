import vista.MenuPrincipal;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Clase principal del sistema de inventario y reportes.
 * Proyecto Semana 7: Reportes con Java, JDBC, Swing y JasperReports.
 */
public class Main {

    public static void main(String[] args) {
        configurarLookAndFeel();

        SwingUtilities.invokeLater(() -> {
            try {
                MenuPrincipal ventana = new MenuPrincipal();
                ventana.setTitle("Sistema de Inventario y Reportes - Tienda de Electrónicos");
                ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                ventana.setLocationRelativeTo(null);
                ventana.setVisible(true);

                System.out.println("Sistema iniciado correctamente.");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                        null,
                        "No fue posible iniciar el sistema.\nDetalle: " + e.getMessage(),
                        "Error de inicio",
                        JOptionPane.ERROR_MESSAGE
                );
                e.printStackTrace();
            }
        });
    }

    private static void configurarLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("No se pudo aplicar el estilo visual del sistema: " + e.getMessage());
        }
    }
}
