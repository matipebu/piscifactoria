package BD;
/**
 * Esta clase representa un pedido realizado por un cliente para un determinado producto.
 */
public class Pedido {
    private int numeroReferencia;
    private int idCliente;
    private int idPez;
    private int cantidadSolicitada;
    private int cantidadEnviada;
    private String nombrePartida; 

    /**
     * Constructor de la clase Pedido.
     * @param numeroReferencia Número de referencia del pedido
     * @param idCliente ID del cliente que realizó el pedido
     * @param idPez ID del producto solicitado
     * @param cantidadSolicitada Cantidad solicitada del producto
     * @param cantidadEnviada Cantidad enviada del producto
     */
    public Pedido(int numeroReferencia, int idCliente, int idPez, int cantidadSolicitada, int cantidadEnviada) {
        this.numeroReferencia = numeroReferencia;
        this.idCliente = idCliente;
        this.idPez = idPez;
        this.cantidadSolicitada = cantidadSolicitada;
        this.cantidadEnviada = cantidadEnviada;
        this.nombrePartida = nombrePartida; 
    }



  /**
     * Devuelve una representación de cadena de este objeto Pedido.
     * @return Una cadena que representa el objeto Pedido
     */
    @Override
    public String toString() {
        return "Pedido{" +
                "numeroReferencia=" + numeroReferencia +
                ", idCliente=" + idCliente +
                ", idPez=" + idPez +
                ", cantidadSolicitada=" + cantidadSolicitada +
                ", cantidadEnviada=" + cantidadEnviada +
                ", nombrePartida='" + nombrePartida + '\'' + 
                '}';
    }

    public int getNumeroReferencia() {
        return numeroReferencia;
    }

    public void setNumeroReferencia(int numeroReferencia) {
        this.numeroReferencia = numeroReferencia;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getIdPez() {
        return idPez;
    }

    public void setIdPez(int idPez) {
        this.idPez = idPez;
    }

    public int getCantidadSolicitada() {
        return cantidadSolicitada;
    }

    public void setCantidadSolicitada(int cantidadSolicitada) {
        this.cantidadSolicitada = cantidadSolicitada;
    }

    public int getCantidadEnviada() {
        return cantidadEnviada;
    }

    public void setCantidadEnviada(int cantidadEnviada) {
        this.cantidadEnviada = cantidadEnviada;
    }
}
