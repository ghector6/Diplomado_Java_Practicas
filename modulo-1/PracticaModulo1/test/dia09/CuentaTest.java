package dia09;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CuentaTest {
    private Cuenta cuenta;
    @BeforeEach
    protected void setUp(){
        cuenta = new Cuenta("Ana", 1000.0);
    }
    @Test
    @DisplayName("Regresa el saldo de Ana con saldo 1000")
    void revisaSaldoDeCuentaConTitularAna() {
        assertEquals(1000.0,cuenta.getSaldo());
    }
    @Test
    @DisplayName("Regresa el saldo inicial (1000) + el depositado de (500) para total de 1500.0")
    void revisaDepositoReflejado() {
        cuenta.depositar(500);
        assertEquals(1500.0,cuenta.getSaldo());
    }
    @Test
    @DisplayName("Depositar 0 lanza excepción de monto inválido")
    void depositarCeroGeneraExcepcion() {
        MontoInvalidoExcepcion e  =  assertThrows(MontoInvalidoExcepcion.class, () ->
                cuenta.depositar(0));
        assertEquals("El depósito debe ser mayor que cero",  e.getMessage());
    }
    @Test
    @DisplayName("Corrobora que retiro decremente el monto 1000 - 300 = 700")
    void retiraMontoMenorASaldo() throws SaldoInsuficienteExcepcion {
        cuenta.retirar(300);
        assertEquals(700.0,cuenta.getSaldo());
    }
    @Test
    @DisplayName("Comprueba la Excepcion SaldoInsuficiente se lance y revisa su mensaje")
    void retirarMontoMayorASaldoLanzaExcepcion() {
        SaldoInsuficienteExcepcion e = assertThrows(SaldoInsuficienteExcepcion.class, () ->
                cuenta.retirar(5000));
        assertEquals("Saldo insuficiente: disponible 1000.0, solicitado 5000.0",
                e.getMessage());
    }
    @Test
    @DisplayName("al retirar -10 de una cuenta con 1000, comprueba saldo intacto y excepción lanzada")
    void retirarMontoNegativoASaldoLanzaExcepcion() {
        assertAll(
                () -> assertThrows(MontoInvalidoExcepcion.class, () ->
                        cuenta.retirar(-10)),
                () -> assertEquals(1000.0, cuenta.getSaldo() )
        );
    }

}
