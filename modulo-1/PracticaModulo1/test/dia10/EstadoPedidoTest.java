package dia10;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.params.provider.EnumSource.Mode.EXCLUDE;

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
    @ParameterizedTest(name = "{index}: {0} es un estado final")
    @DisplayName("Comprueba que los estados sean finales")
    @EnumSource(names = {"ENTREGADO", "CANCELADO"})
    public void estadosFinalesTrue(EstadoPedido estado) {
        assertTrue(estado.esFinal());
    }
    @ParameterizedTest(name = "{index}: {0} no es un estado final")
    @DisplayName("Comprueba los estados que no son finales")
    @EnumSource(mode = EXCLUDE, names = {"ENTREGADO", "CANCELADO"})
    public void estadosNoFinalesFalse(EstadoPedido estado) {
        assertFalse(estado.esFinal());
    }
    @Test
    @DisplayName("Regresa la siguiente constante del ENUM")
    public void compruebaSiguienteConstante() {
        assertAll(
                () -> assertEquals(EstadoPedido.PREPARANDO, EstadoPedido.RECIBIDO.siguiente()),
                () -> assertEquals(EstadoPedido.ENTREGADO, EstadoPedido.ENVIADO.siguiente())
        );
    }
    @ParameterizedTest(name = "{index}: {0} es un estado final, no contiene siguiente")
    @DisplayName(("Comprueba que para las dos constantes CANCELADO y ENTREGADO no haya siguiente"))
    @EnumSource(names = {"ENTREGADO", "CANCELADO"})
    public void lanzaExcepcion(EstadoPedido estado) {
        assertThrows(IllegalArgumentException.class, () -> estado.siguiente());
    }

    @Test
    @DisplayName("Comprueba Enviado y su ordinal")
    public void compruebaEnviadoYSuOrdinal() {
        assertAll(
                () -> assertEquals(EstadoPedido.ENVIADO, EstadoPedido.valueOf("ENVIADO")),
                () -> assertEquals(2, EstadoPedido.ENVIADO.ordinal())
        );
    }
    @Test
    @DisplayName("Comprueba que una constante que no existe aviente una excepcion")
    public void compruebaExcepcionValorInexistente(){
        assertThrows(IllegalArgumentException.class, () -> EstadoPedido.valueOf("PERDIDO"));
    }
    @Test
    @DisplayName("Comprueba que una constante en diferente letter case falle")
    public void compruebaExcepcionValorNoMatch(){
        assertThrows(IllegalArgumentException.class, () -> EstadoPedido.valueOf("enviado"));
    }
}
