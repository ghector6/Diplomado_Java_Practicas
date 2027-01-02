package dia10;

public class PruebaPedidos {
    public static String mensajeCliente(EstadoPedido estado){
        return switch (estado) {
            case RECIBIDO -> "Recibimos tu pedido";
            case PREPARANDO -> "Estamos preparando tu pedido";
            case ENVIADO -> "Tu pedido va en camino";
            case ENTREGADO -> "Gracias por tu compra";
            case CANCELADO -> "Tu pedido fue cancelado";
        };
    }

    public static void main(String[] args) {
        EstadoPedido estado = EstadoPedido.RECIBIDO;
        while(!estado.esFinal()){
            System.out.println(estado + " (" + estado.getDiasEstimados() + " días): " + mensajeCliente(estado));
            estado = estado.siguiente();
        }
        System.out.println("Estado final: " + estado.getDescripcion());
        String[] estados = {"ENVIADO", "PERDIDO", "enviado"};
        for(int i = 0; i < estados.length; i++){
             try{
                 EstadoPedido estadoActual = EstadoPedido.valueOf(estados[i]);
                 System.out.println(estados[i] + " -> posición " + estadoActual.ordinal());
             }catch (IllegalArgumentException e){
                 System.out.println(estados[i] + " no es un estado válido");
             }

        }
    }

}
