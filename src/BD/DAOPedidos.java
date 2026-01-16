package BD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DAOPedidos {

    private static PreparedStatement obtenerPedidosStatement;
    private static PreparedStatement obtenerPedidoPorReferenciaStatement;
    private static PreparedStatement añadirPedidoStatement;
    private static PreparedStatement actualizarCantidadEnviadaStatement;
    private static PreparedStatement calcularCantidadPecesStatement;
    private static PreparedStatement eliminarPedidoStatement;
    private static PreparedStatement borrarTodosLosPedidosStatement;
    private static PreparedStatement obtenerMaximoIdPedidoStatement;
    private static PreparedStatement obtenerNombreClienteStatement;
    private static PreparedStatement obtenerNombrePezStatement;

    private DAOPedidos() {}

    private static void prepararConsultas(Connection conexion) {
        try {
            obtenerPedidosStatement = conexion.prepareStatement("SELECT * FROM Pedido");
            obtenerPedidoPorReferenciaStatement = conexion.prepareStatement("SELECT * FROM Pedido WHERE numero_referencia = ?");
            añadirPedidoStatement = conexion.prepareStatement("INSERT INTO Pedido (numero_referencia, id_cliente, id_pez, cantidad_solicitada, cantidad_enviada) VALUES (?, ?, ?, ?, ?)");
            actualizarCantidadEnviadaStatement = conexion.prepareStatement("UPDATE Pedido SET cantidad_enviada = cantidad_enviada + ? WHERE numero_referencia = ?");
            calcularCantidadPecesStatement = conexion.prepareStatement("SELECT cantidad_solicitada FROM Pedido WHERE numero_referencia = ?");
            eliminarPedidoStatement = conexion.prepareStatement("DELETE FROM Pedido WHERE numero_referencia = ?");
            borrarTodosLosPedidosStatement = conexion.prepareStatement("DELETE FROM Pedido");
            obtenerMaximoIdPedidoStatement = conexion.prepareStatement("SELECT MAX(numero_referencia) AS max_id FROM Pedido");
            obtenerNombreClienteStatement = conexion.prepareStatement("SELECT nombre FROM Cliente WHERE id_cliente = ?");
            obtenerNombrePezStatement = conexion.prepareStatement("SELECT nombre FROM Pez WHERE id_pez = ?");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public static void cerrarStatement() {
       try {
        obtenerPedidosStatement.close();
        obtenerPedidoPorReferenciaStatement.close(); 
        añadirPedidoStatement.close();
        actualizarCantidadEnviadaStatement.close();
        calcularCantidadPecesStatement.close();
        eliminarPedidoStatement.close();
        borrarTodosLosPedidosStatement.close();
        obtenerMaximoIdPedidoStatement.close();
        obtenerNombreClienteStatement.close();
        obtenerNombrePezStatement.close();
    } catch (SQLException e) {
        e.printStackTrace();
    }
     
       
    }
    private static void comprobación() {
        if (obtenerPedidosStatement == null || obtenerPedidoPorReferenciaStatement == null || añadirPedidoStatement == null || actualizarCantidadEnviadaStatement == null || calcularCantidadPecesStatement == null || eliminarPedidoStatement == null || borrarTodosLosPedidosStatement == null || obtenerMaximoIdPedidoStatement == null || obtenerNombreClienteStatement == null || obtenerNombrePezStatement == null) {
            prepararConsultas(Conexion.getInstancia());
        }
    }

    public static ResultSet obtenerPedidos() {
        comprobación();
        return ejecutar(obtenerPedidosStatement);
    }

    public static ResultSet obtenerPedidoPorReferencia(int numeroReferencia) {
        comprobación();
        try {
            obtenerPedidoPorReferenciaStatement.setInt(1, numeroReferencia);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ejecutar(obtenerPedidoPorReferenciaStatement);
    }

    public static ResultSet obtenerNombreCliente(int idCliente) {
        comprobación();
        try {
            obtenerNombreClienteStatement.setInt(1, idCliente);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ejecutar(obtenerNombreClienteStatement);
    }

    public static ResultSet obtenerNombrePez(int idPez) {
        comprobación();
        try {
            obtenerNombrePezStatement.setInt(1, idPez);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ejecutar(obtenerNombrePezStatement);
    }

    public static void añadirPedido(Pedido pedido) {
        comprobación();
        try {
            añadirPedidoStatement.setInt(1, pedido.getNumeroReferencia());
            añadirPedidoStatement.setInt(2, pedido.getIdCliente());
            añadirPedidoStatement.setInt(3, pedido.getIdPez());
            añadirPedidoStatement.setInt(4, pedido.getCantidadSolicitada());
            añadirPedidoStatement.setInt(5, pedido.getCantidadEnviada());
            añadirPedidoStatement.executeUpdate();
            System.out.println("Pedido añadido correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void actualizarCantidadEnviada(int numeroReferencia, int cantidadEnviada) {
        comprobación();
        try {
            actualizarCantidadEnviadaStatement.setInt(1, cantidadEnviada);
            actualizarCantidadEnviadaStatement.setInt(2, numeroReferencia);
            actualizarCantidadEnviadaStatement.executeUpdate();
            System.out.println("Cantidad enviada actualizada correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static int calcularCantidadPeces(Pedido pedido) {
        comprobación();
        int cantidadNecesaria = 0;
        try {
            calcularCantidadPecesStatement.setInt(1, pedido.getNumeroReferencia());
            try (ResultSet resultSet = calcularCantidadPecesStatement.executeQuery()) {
                if (resultSet.next()) {
                    int cantidadSolicitada = resultSet.getInt("cantidad_solicitada");
                    cantidadNecesaria = cantidadSolicitada - pedido.getCantidadEnviada();
                    if (cantidadNecesaria <= 0) {
                        cantidadNecesaria = 0;
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cantidadNecesaria;
    }

    public static void eliminarPedido(int numeroReferencia) {
        comprobación();
        try {
            eliminarPedidoStatement.setInt(1, numeroReferencia);
            eliminarPedidoStatement.executeUpdate();
            System.out.println("Pedido eliminado correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void borrarTodosLosPedidos() {
        comprobación();
        try {
            borrarTodosLosPedidosStatement.executeUpdate();
            System.out.println("Todos los pedidos han sido eliminados correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static int obtenerMaximoIdPedido() {
        comprobación();
        int maximoId = -1;
        try (ResultSet resultSet = obtenerMaximoIdPedidoStatement.executeQuery()) {
            if (resultSet.next()) {
                maximoId = resultSet.getInt("max_id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return maximoId;
    }
    

    private static ResultSet ejecutar(PreparedStatement statement) {
        ResultSet result = null;
        try {
            result = statement.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }
}
