package dia09;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CuentaTest {
    private Cuenta cuenta;
    @Test
    @DisplayName("Regresa el saldo de Ana con saldo 1000")
    void revisaSaldoDeCuentaConTitularAna() {
        cuenta = new Cuenta("Ana", 1000.0);
        assertEquals(1000.0,cuenta.getSaldo());
    }
}
