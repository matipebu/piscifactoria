package BD;

public class Pedido {
    private int numeroReferencia;
    private int idCliente;
    private int idPez;
    private int cantidadSolicitada;
    private int cantidadEnviada;

    private String nombrePartida; // Nuevo atributo

    public Pedido(int numeroReferencia, int idCliente, int idPez, int cantidadSolicitada, int cantidadEnviada) {
        this.numeroReferencia = numeroReferencia;
        this.idCliente = idCliente;
        this.idPez = idPez;
        this.cantidadSolicitada = cantidadSolicitada;
        this.cantidadEnviada = cantidadEnviada;
        this.nombrePartida = nombrePartida; // Asignación del nuevo atributo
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



    @Override
    public String toString() {
        return "Pedido{" +
                "numeroReferencia=" + numeroReferencia +
                ", idCliente=" + idCliente +
                ", idPez=" + idPez +
                ", cantidadSolicitada=" + cantidadSolicitada +
                ", cantidadEnviada=" + cantidadEnviada +
                ", nombrePartida='" + nombrePartida + '\'' + // Incluir el nuevo atributo en el toString()
                '}';
    }
}
