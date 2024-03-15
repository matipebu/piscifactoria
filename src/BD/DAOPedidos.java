package BD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DAOPedidos {
    public static List<Pedido> obtenerPedidos() {
        List<Pedido> pedidos = new ArrayList<>();
        String sql = "SELECT * FROM Pedido";
        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement statement = conexion.prepareStatement(sql);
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

    public static void añadirPedido(Pedido pedido) {
        String sql = "INSERT INTO Pedido (numero_referencia, id_cliente, id_pez, cantidad_solicitada, cantidad_enviada) VALUES (?, ?, ?, ?, ?)";
        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement statement = conexion.prepareStatement(sql)) {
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

    public static void actualizarCantidadEnviada(int numeroReferencia, int cantidadEnviada) {
        String sql = "UPDATE Pedido SET cantidad_enviada = ? WHERE numero_referencia = ?";
        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement statement = conexion.prepareStatement(sql)) {
            statement.setInt(1, cantidadEnviada);
            statement.setInt(2, numeroReferencia);
            statement.executeUpdate();
            System.out.println("Cantidad enviada actualizada correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void eliminarPedido(int numeroReferencia) {
        String sql = "DELETE FROM Pedido WHERE numero_referencia = ?";
        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement statement = conexion.prepareStatement(sql)) {
            statement.setInt(1, numeroReferencia);
            statement.executeUpdate();
            System.out.println("Pedido eliminado correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public static void borrarTodosLosPedidos() {
        String sql = "DELETE FROM Pedido";
        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement statement = conexion.prepareStatement(sql)) {
            statement.executeUpdate();
            System.out.println("Todos los pedidos han sido eliminados correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
