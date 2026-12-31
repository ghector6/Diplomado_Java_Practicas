package dia09;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CuentaTest {
    private Cuenta cuenta;
    @BeforeEach
    public void setUp(){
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
}
