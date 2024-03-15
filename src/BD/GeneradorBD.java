package BD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class GeneradorBD {
    public static void crearTablas() {
        try (Connection conexion = Conexion.obtenerConexion()) {
            if (tablasExisten(conexion)) {
                System.out.println("Tablas ya existentes.");
            } else {
                String clientes = "CREATE TABLE IF NOT EXISTS Cliente ("
                        + "id_cliente INT PRIMARY KEY,"
                        + "nombre VARCHAR(100),"
                        + "NIF VARCHAR(20) UNIQUE,"
                        + "telefono VARCHAR(20)"
                        + ")";
                String peces = "CREATE TABLE IF NOT EXISTS Pez ("
                        + "id_pez INT PRIMARY KEY,"
                        + "nombre VARCHAR(100),"
                        + "nombre_cientifico VARCHAR(100)"
                        + ")";
                String pedidos = "CREATE TABLE IF NOT EXISTS Pedido ("
                        + "numero_referencia INT PRIMARY KEY,"
                        + "id_cliente INT,"
                        + "id_pez INT,"
                        + "cantidad_solicitada INT,"
                        + "cantidad_enviada INT,"
                        + "FOREIGN KEY (id_cliente) REFERENCES Cliente(id_cliente),"
                        + "FOREIGN KEY (id_pez) REFERENCES Pez(id_pez)"
                        + ")";

                crearTabla(conexion, clientes);
                crearTabla(conexion, peces);
                crearTabla(conexion, pedidos);

                System.out.println("Tablas creadas correctamente.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static boolean tablasExisten(Connection conexion) throws SQLException {
        String sql = "SHOW TABLES LIKE 'Cliente'";
        try (PreparedStatement statement = conexion.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            return resultSet.next();
        }
    }

    private static void crearTabla(Connection conexion, String sql) throws SQLException {
        try (PreparedStatement statement = conexion.prepareStatement(sql)) {
            statement.execute();
        }
    }
    public static void añadirClientes() {
        try (Connection conexion = Conexion.obtenerConexion()) {
            String insertCliente = "INSERT INTO Cliente (id_cliente, nombre, NIF, telefono) VALUES (?, ?, ?, ?)";
            try (PreparedStatement statement = conexion.prepareStatement(insertCliente)) {
                // Cliente 1
                statement.setInt(1, 1);
                statement.setString(2, "Juan Pérez");
                statement.setString(3, "12345678A");
                statement.setString(4, "+34123456789");
                statement.addBatch();

                // Cliente 2
                statement.setInt(1, 2);
                statement.setString(2, "María Gómez");
                statement.setString(3, "87654321B");
                statement.setString(4, "+34987654321");
                statement.addBatch();

                // Cliente 3
                statement.setInt(1, 3);
                statement.setString(2, "Pedro Martínez");
                statement.setString(3, "98765432C");
                statement.setString(4, "+34987654321");
                statement.addBatch();

                // Cliente 4
                statement.setInt(1, 4);
                statement.setString(2, "Ana López");
                statement.setString(3, "54321678D");
                statement.setString(4, "+34987654321");
                statement.addBatch();

                // Cliente 5
                statement.setInt(1, 5);
                statement.setString(2, "Carlos Sánchez");
                statement.setString(3, "87654321E");
                statement.setString(4, "+34987654321");
                statement.addBatch();

                // Cliente 6
                statement.setInt(1, 6);
                statement.setString(2, "Laura Ruiz");
                statement.setString(3, "12348765F");
                statement.setString(4, "+34987654321");
                statement.addBatch();

                // Cliente 7
                statement.setInt(1, 7);
                statement.setString(2, "Sara Fernández");
                statement.setString(3, "23456789G");
                statement.setString(4, "+34987654321");
                statement.addBatch();

                // Cliente 8
                statement.setInt(1, 8);
                statement.setString(2, "David Alonso");
                statement.setString(3, "34567891H");
                statement.setString(4, "+34987654321");
                statement.addBatch();

                // Cliente 9
                statement.setInt(1, 9);
                statement.setString(2, "Elena García");
                statement.setString(3, "45678912I");
                statement.setString(4, "+34987654321");
                statement.addBatch();

                // Cliente 10
                statement.setInt(1, 10);
                statement.setString(2, "Mario Rodríguez");
                statement.setString(3, "56789123J");
                statement.setString(4, "+34987654321");
                statement.addBatch();

                statement.executeBatch();
                System.out.println("Clientes añadidos correctamente.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


}
