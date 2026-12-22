package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Centraliza la conexión JDBC con MySQL.
 *
 * Variables de entorno:
 * DB_URL, DB_USER y DB_PASSWORD.
 * APP_ENV=production exige que las tres estén configuradas.
 */
public final class ConexionBD {

    private static final String URL_DESARROLLO =
            "jdbc:mysql://localhost:3306/tienda_electronicos?serverTimezone=America/Santiago";

    private ConexionBD() {
        // Evita instanciar la clase de conexión.
    }

    public static Connection conectar() throws SQLException {
        String environment = System.getenv().getOrDefault("APP_ENV", "development");
        String url = System.getenv("DB_URL");
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        if ("production".equalsIgnoreCase(environment)) {
            if (isBlank(url) || isBlank(user) || isBlank(password)) {
                throw new SQLException(
                        "Faltan variables DB_URL, DB_USER o DB_PASSWORD para producción."
                );
            }
        } else {
            if (isBlank(url)) {
                url = URL_DESARROLLO;
            }
            if (isBlank(user)) {
                user = "root";
            }
            if (password == null) {
                password = "";
            }
        }

        return DriverManager.getConnection(url, user, password);
    }

    private static boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
