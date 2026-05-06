package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Centraliza la conexión JDBC con MySQL.
 * Modifique USUARIO y CLAVE según la configuración local de MySQL.
 */
public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/tienda_electronicos"
            + "?useSSL=false&serverTimezone=America/Santiago&allowPublicKeyRetrieval=true";
    private static final String USUARIO = "root";
    private static final String CLAVE = "";

    private ConexionBD() {
        // Evita instanciar la clase de conexión.
    }

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}
