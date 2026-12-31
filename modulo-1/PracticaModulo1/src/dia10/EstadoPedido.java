package dia10;

public enum EstadoPedido {
    RECIBIDO("Pedido recibido", 1),
    PREPARANDO("En preparación", 2),
    ENVIADO("En camino", 3),
    ENTREGADO("Entregado al cliente", 0),
    CANCELADO("Pedido cancelado", 0);
    private final String descripcion;
    private final int diasEstimados;
    private EstadoPedido(String descripcion, int diasEstimados) {
        this.descripcion = descripcion;
        this.diasEstimados = diasEstimados;
    }
    public boolean esFinal() {
        return ENTREGADO == this || CANCELADO == this;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getDiasEstimados() {
        return diasEstimados;
    }
}
