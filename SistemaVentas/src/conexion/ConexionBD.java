
package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL = "jdbc:sqlite:SistemaVentas/inventario.db";

    public static String probarConexion() {

        try (Connection conexion = DriverManager.getConnection(URL)) {

            return "Conexión exitosa con SQLite.";

        } catch (SQLException e) {

            return "Error de conexión: " + e.getMessage();
        }
    }
}
