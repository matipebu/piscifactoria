package BD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String URL = "jdbc:mysql://localhost:3306/piscifactoria";
    private static final String USUARIO = "root";
    private static final String CONTRASENA = "root";
    private static Connection instancia = null;

    private Conexion() {
        // Constructor privado para evitar instanciación externa
    }

    public static Connection obtenerConexion() throws SQLException {
        if (instancia == null) {
            instancia = DriverManager.getConnection(URL, USUARIO, CONTRASENA);
        }
        return instancia;
    }
}
