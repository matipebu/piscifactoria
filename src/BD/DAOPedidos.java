package BD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DAOPedidos {
    public static List<Pedido> obtenerPedidos(Connection conexion) {
        List<Pedido> pedidos = new ArrayList<>();
        String sql = "SELECT * FROM Pedido";
        try (PreparedStatement statement = conexion.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                int numeroReferencia = resultSet.getInt("numero_referencia");
                int idCliente = resultSet.getInt("id_cliente");
                int idPez = resultSet.getInt("id_pez");
                int cantidadSolicitada = resultSet.getInt("cantidad_solicitada");
                int cantidadEnviada = resultSet.getInt("cantidad_enviada");

                Pedido pedido = new Pedido(numeroReferencia, idCliente, idPez, cantidadSolicitada, cantidadEnviada);
                pedidos.add(pedido);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return pedidos;
    }
    public static Pedido obtenerPedidoPorReferencia(Connection conexion, int numeroReferencia) {
        Pedido pedido = null;
        String sql = "SELECT * FROM Pedido WHERE numero_referencia = ?";
        try (PreparedStatement statement = conexion.prepareStatement(sql)) {
            statement.setInt(1, numeroReferencia);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    int idCliente = resultSet.getInt("id_cliente");
                    int idPez = resultSet.getInt("id_pez");
                    int cantidadSolicitada = resultSet.getInt("cantidad_solicitada");
                    int cantidadEnviada = resultSet.getInt("cantidad_enviada");

                    pedido = new Pedido(numeroReferencia, idCliente, idPez, cantidadSolicitada, cantidadEnviada);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return pedido;
    }

    public static void añadirPedido(Connection conexion, Pedido pedido) {
        String sql = "INSERT INTO Pedido (numero_referencia, id_cliente, id_pez, cantidad_solicitada, cantidad_enviada) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement statement = conexion.prepareStatement(sql)) {
            statement.setInt(1, pedido.getNumeroReferencia());
            statement.setInt(2, pedido.getIdCliente());
            statement.setInt(3, pedido.getIdPez());
            statement.setInt(4, pedido.getCantidadSolicitada());
            statement.setInt(5, pedido.getCantidadEnviada());
            statement.executeUpdate();
            System.out.println("Pedido añadido correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void actualizarCantidadEnviada(Connection conexion, int numeroReferencia, int cantidadEnviada) {
        String sqlUpdate = "UPDATE Pedido SET cantidad_enviada = cantidad_enviada + ? WHERE numero_referencia = ?";
        try (PreparedStatement statement = conexion.prepareStatement(sqlUpdate)) {
            statement.setInt(1, cantidadEnviada);
            statement.setInt(2, numeroReferencia);
            statement.executeUpdate();
            System.out.println("Cantidad enviada actualizada correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public static int calcularCantidadPeces(Connection conexion, Pedido pedido) throws SQLException {
        int cantidadNecesaria = 0;

        // Consulta SQL para obtener la cantidad solicitada en el pedido
        String consulta = "SELECT cantidad_solicitada FROM Pedido WHERE numero_referencia = ?";

        try (PreparedStatement statement = conexion.prepareStatement(consulta)) {
            statement.setInt(1, pedido.getNumeroReferencia());
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    int cantidadSolicitada = resultSet.getInt("cantidad_solicitada");
                    cantidadNecesaria = cantidadSolicitada - pedido.getCantidadEnviada();
                    // Si la cantidad necesaria es menor o igual a cero, se devuelve cero
                    if (cantidadNecesaria <= 0) {
                        cantidadNecesaria = 0;
                    }
                }
            }
        }

        return cantidadNecesaria;
    }
    public static void eliminarPedido(Connection conexion, int numeroReferencia) {
        String sql = "DELETE FROM Pedido WHERE numero_referencia = ?";
        try (PreparedStatement statement = conexion.prepareStatement(sql)) {
            statement.setInt(1, numeroReferencia);
            statement.executeUpdate();
            System.out.println("Pedido eliminado correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void borrarTodosLosPedidos(Connection conexion) {
        String sql = "DELETE FROM Pedido";
        try (PreparedStatement statement = conexion.prepareStatement(sql)) {
            statement.executeUpdate();
            System.out.println("Todos los pedidos han sido eliminados correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public int obtenerMaximoIdPedido(Connection conexion) {
        int maximoId = -1; // Valor predeterminado si no se encuentra ningún pedido
        String sql = "SELECT MAX(numero_referencia) AS max_id FROM Pedido";
        try (PreparedStatement statement = conexion.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            if (resultSet.next()) {
                maximoId = resultSet.getInt("max_id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return maximoId;
    }
    public static String obtenerNombreCliente(Connection conexion, int idCliente) {
        String nombreCliente = null;
        String sql = "SELECT nombre FROM Cliente WHERE id_cliente = ?";
        try (PreparedStatement statement = conexion.prepareStatement(sql)) {
            statement.setInt(1, idCliente);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    nombreCliente = resultSet.getString("nombre");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return nombreCliente;
    }

    public static String obtenerNombrePez(Connection conexion, int idPez) {
        String nombrePez = null;
        String sql = "SELECT nombre FROM Pez WHERE id_pez = ?";
        try (PreparedStatement statement = conexion.prepareStatement(sql)) {
            statement.setInt(1, idPez);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    nombrePez = resultSet.getString("nombre");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return nombrePez;
    }
}
