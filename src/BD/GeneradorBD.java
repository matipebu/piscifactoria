package BD;

import propiedades.AlmacenPropiedades;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class GeneradorBD {
    public static void crearTablas() {
        try {
            Connection conexion = Conexion.getInstancia();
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
    public static void anadirClientes() {
        try {
            Connection conexion = Conexion.getInstancia();
            String insertCliente = "INSERT INTO Cliente (id_cliente, nombre, NIF, telefono) VALUES (?, ?, ?, ?)";
            String verificarCliente = "SELECT COUNT(*) FROM Cliente WHERE id_cliente = ?";
            try (PreparedStatement verificarStatement = conexion.prepareStatement(verificarCliente);
                 PreparedStatement statement = conexion.prepareStatement(insertCliente)) {


                if (!existeCliente(2, verificarStatement)) {
                    // Cliente 1
                    statement.setInt(1, 1);
                    statement.setString(2, "Juan Pérez");
                    statement.setString(3, "12345678A");
                    statement.setString(4, "+34123456789");
                    statement.addBatch();
                }

                if (!existeCliente(2, verificarStatement)) {
                    // Cliente 2
                    statement.setInt(1, 2);
                    statement.setString(2, "María Gómez");
                    statement.setString(3, "87654321B");
                    statement.setString(4, "+34987654321");
                    statement.addBatch();
                }

                if (!existeCliente(3, verificarStatement)) {
                    // Cliente 3
                    statement.setInt(1, 3);
                    statement.setString(2, "Pedro Martínez");
                    statement.setString(3, "98765432C");
                    statement.setString(4, "+34987654321");
                    statement.addBatch();
                }

                if (!existeCliente(4, verificarStatement)) {
                    // Cliente 4
                    statement.setInt(1, 4);
                    statement.setString(2, "Ana López");
                    statement.setString(3, "54321678D");
                    statement.setString(4, "+34987654321");
                    statement.addBatch();
                }

                if (!existeCliente(5, verificarStatement)) {
                    // Cliente 5
                    statement.setInt(1, 5);
                    statement.setString(2, "Carlos Sánchez");
                    statement.setString(3, "87654321E");
                    statement.setString(4, "+34987654321");
                    statement.addBatch();
                }

                if (!existeCliente(6, verificarStatement)) {
                    // Cliente 6
                    statement.setInt(1, 6);
                    statement.setString(2, "Laura Ruiz");
                    statement.setString(3, "12348765F");
                    statement.setString(4, "+34987654321");
                    statement.addBatch();
                }

                if (!existeCliente(7, verificarStatement)) {
                    // Cliente 7
                    statement.setInt(1, 7);
                    statement.setString(2, "Sara Fernández");
                    statement.setString(3, "23456789G");
                    statement.setString(4, "+34987654321");
                    statement.addBatch();
                }

                if (!existeCliente(8, verificarStatement)) {
                    // Cliente 8
                    statement.setInt(1, 8);
                    statement.setString(2, "David Alonso");
                    statement.setString(3, "34567891H");
                    statement.setString(4, "+34987654321");
                    statement.addBatch();
                }

                if (!existeCliente(9, verificarStatement)) {
                    // Cliente 9
                    statement.setInt(1, 9);
                    statement.setString(2, "Elena García");
                    statement.setString(3, "45678912I");
                    statement.setString(4, "+34987654321");
                    statement.addBatch();
                }

                if (!existeCliente(10, verificarStatement)) {
                    // Cliente 10
                    statement.setInt(1, 10);
                    statement.setString(2, "Mario Rodríguez");
                    statement.setString(3, "56789123J");
                    statement.setString(4, "+34987654321");
                    statement.addBatch();
                }

                statement.executeBatch();
                System.out.println("Clientes añadidos correctamente.");

                // Ejecutar la operación batch si hay inserciones pendientes
                if (statement.executeBatch().length > 0) {
                    System.out.println("Clientes añadidos correctamente.");
                } else {
                    System.out.println("No se añadió ningún cliente, ya existían en la base de datos.");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static boolean existeCliente(int idCliente, PreparedStatement statement) throws SQLException {
        statement.setInt(1, idCliente);
        try (ResultSet resultSet = statement.executeQuery()) {
            if (resultSet.next()) {
                return resultSet.getInt(1) > 0;
            }
        }
        return false;
    }
    public static void anadirPeces() {
        try {
            Connection conexion = Conexion.getInstancia();
            String insertPez = "INSERT INTO Pez (id_pez, nombre, nombre_cientifico) VALUES (?, ?, ?)";
            String verificarPez = "SELECT COUNT(*) FROM Pez WHERE id_pez = ?";
            try (PreparedStatement verificarStatement = conexion.prepareStatement(verificarPez);
                 PreparedStatement statement = conexion.prepareStatement(insertPez)) {

                if (!existePez(1, verificarStatement)) {
                    // Pez 1
                    statement.setInt(1, 1);
                    statement.setString(2, AlmacenPropiedades.TILAPIA_NILO.getNombre());
                    statement.setString(3, AlmacenPropiedades.TILAPIA_NILO.getCientifico());
                    statement.addBatch();
                }

                if (!existePez(2, verificarStatement)) {
                    // Pez 2
                    statement.setInt(1, 2);
                    statement.setString(2, AlmacenPropiedades.LUCIO_NORTE.getNombre());
                    statement.setString(3, AlmacenPropiedades.LUCIO_NORTE.getCientifico());
                    statement.addBatch();
                }

                if (!existePez(3, verificarStatement)) {
                    // Pez 3
                    statement.setInt(1, 3);
                    statement.setString(2,AlmacenPropiedades.CORVINA.getNombre() );
                    statement.setString(3,AlmacenPropiedades.CORVINA.getCientifico() );
                    statement.addBatch();
                }
                if (!existePez(4, verificarStatement)) {
                    // Pez 4
                    statement.setInt(1, 4);
                    statement.setString(2,AlmacenPropiedades.SALMON_CHINOOK.getNombre() );
                    statement.setString(3, AlmacenPropiedades.SALMON_CHINOOK.getCientifico());
                    statement.addBatch();
                }

                if (!existePez(5, verificarStatement)) {
                    // Pez 5
                    statement.setInt(1, 5);
                    statement.setString(2,AlmacenPropiedades.PEJERREY.getNombre() );
                    statement.setString(3,AlmacenPropiedades.PEJERREY.getCientifico() );
                    statement.addBatch();
                }
                if (!existePez(6, verificarStatement)) {
                    // Pez 6
                    statement.setInt(1, 6);
                    statement.setString(2,AlmacenPropiedades.LENGUADO_EUROPEO.getNombre() );
                    statement.setString(3,AlmacenPropiedades.LENGUADO_EUROPEO.getCientifico() );
                    statement.addBatch();
                }
                if (!existePez(7, verificarStatement)) {
                    // Pez 7
                    statement.setInt(1, 7);
                    statement.setString(2,AlmacenPropiedades.CABALLA.getNombre() );
                    statement.setString(3, AlmacenPropiedades.CABALLA.getCientifico());
                    statement.addBatch();
                }
                if (!existePez(8, verificarStatement)) {
                    // Pez 8
                    statement.setInt(1, 8);
                    statement.setString(2,AlmacenPropiedades.SARGO.getNombre() );
                    statement.setString(3,AlmacenPropiedades.SARGO.getCientifico() );
                    statement.addBatch();
                }

                if (!existePez(9, verificarStatement)) {
                    // Pez 9
                    statement.setInt(1, 9);
                    statement.setString(2,AlmacenPropiedades.ROBALO.getNombre() );
                    statement.setString(3,AlmacenPropiedades.ROBALO.getCientifico() );
                    statement.addBatch();
                }

                if (!existePez(10, verificarStatement)) {
                    // Pez 10
                    statement.setInt(1, 10);
                    statement.setString(2, AlmacenPropiedades.ARENQUE_ATLANTICO.getNombre());
                    statement.setString(3, AlmacenPropiedades.ARENQUE_ATLANTICO.getCientifico());
                    statement.addBatch();
                }
                if (!existePez(11, verificarStatement)) {
                    // Pez 11
                    statement.setInt(1, 11);
                    statement.setString(2, AlmacenPropiedades.DORADA.getNombre());
                    statement.setString(3, AlmacenPropiedades.DORADA.getCientifico());
                    statement.addBatch();
                }
                if (!existePez(12, verificarStatement)) {
                    // Pez 12
                    statement.setInt(1, 12);
                    statement.setString(2,AlmacenPropiedades.SALMON_ATLANTICO.getNombre() );
                    statement.setString(3, AlmacenPropiedades.SALMON_ATLANTICO.getCientifico());
                    statement.addBatch();
                }


                // Ejecutar la operación batch si hay inserciones pendientes
                if (statement.executeBatch().length > 0) {
                    System.out.println("Peces añadidos correctamente.");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Función para verificar si el pez ya existe en la base de datos
    private static boolean existePez(int idPez, PreparedStatement statement) throws SQLException {
        statement.setInt(1, idPez);
        try (ResultSet resultSet = statement.executeQuery()) {
            if (resultSet.next()) {
                return resultSet.getInt(1) > 0;
            }
        }
        return false;
    }




}
