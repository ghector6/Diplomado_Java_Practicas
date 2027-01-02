package dia10;

public class PruebaPedidos {
    public static String mensajeCliente(EstadoPedido estado){
        String mensaje = null;
        switch(estado){
            case RECIBIDO:
                mensaje = "Recibimos tu pedido";
                break;
            case PREPARANDO:
                mensaje = "Estamos preparando tu pedido";
                break;
            case ENVIADO:
                mensaje = "Tu pedido va en camino";
                break;
            case ENTREGADO:
                mensaje = "Gracias por tu compra";
                break;
            case CANCELADO:
                mensaje =  "Tu pedido fue cancelado";
                break;
        }
        return mensaje;
    }

    public static void main(String[] args) {
        EstadoPedido estado = EstadoPedido.RECIBIDO;
        while(!estado.esFinal()){
            System.out.println(estado + " (" + estado.getDiasEstimados() + " días): " + mensajeCliente(estado));
            estado = estado.siguiente();
        }
        System.out.println("Estado final:" + estado.getDescripcion());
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
