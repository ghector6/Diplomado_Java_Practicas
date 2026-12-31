package dia10;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EstadoPedidoTest {
    @Test
    @DisplayName("Comprueba RECIBIDO, su descripción y estimado")
    public void compruebaRecibido() {
       assertAll(
               () -> assertEquals("Pedido recibido", EstadoPedido.RECIBIDO.getDescripcion()),
               () -> assertEquals(1, EstadoPedido.RECIBIDO.getDiasEstimados())
       );
    }
    @Test
    @DisplayName("Comprueba PREPARANDO , su descripción y estimado")
    public void compruebaPreparando() {
        assertAll(
                () -> assertEquals("En preparación", EstadoPedido.PREPARANDO.getDescripcion()),
                () -> assertEquals(2, EstadoPedido.PREPARANDO.getDiasEstimados())
        );
    }
    @Test
    @DisplayName("Comprueba ENVIADO , su descripción y estimado")
    public void compruebaEnviado() {
        assertAll(
                () -> assertEquals("En camino", EstadoPedido.ENVIADO.getDescripcion()),
                () -> assertEquals(3, EstadoPedido.ENVIADO.getDiasEstimados())
        );
    }
    @Test
    @DisplayName("Comprueba ENTREGADO , su descripción y estimado")
    public void compruebaEntregado() {
        assertAll(
                () -> assertEquals("Entregado al cliente", EstadoPedido.ENTREGADO.getDescripcion()),
                () -> assertEquals(0, EstadoPedido.ENTREGADO.getDiasEstimados())
        );
    }
    @Test
    @DisplayName("Comprueba CANCELADO , su descripción y estimado")
    public void compruebaCancelado() {
        assertAll(
                () -> assertEquals("Pedido cancelado", EstadoPedido.CANCELADO.getDescripcion()),
                () -> assertEquals(0, EstadoPedido.CANCELADO.getDiasEstimados())
        );
    }
    @Test
    @DisplayName("Evalua esFinal en ENTREGADO sea true")
    public void esFinalEntregado() {
        assertTrue(EstadoPedido.ENTREGADO.esFinal());
    }
    @Test
    @DisplayName("Evalua esFinal en CANCELADO sea true")
    public void esFinalCancelado() {
        assertTrue(EstadoPedido.CANCELADO.esFinal());
    }
    @Test
    @DisplayName("Evalua esFinal en ENVIADO sea false")
    public void esFinalEnviado() {
        assertFalse(EstadoPedido.ENVIADO.esFinal());
    }
}
