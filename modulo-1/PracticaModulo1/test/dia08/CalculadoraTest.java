package dia08;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraTest {
    private final int[] arr = {10, 20, 30};

    @Test
    void dividirRegresaElCociente(){
        assertEquals(5, Calculadora.dividir(10, 2));
    }

    @Test
    void dividirRegresaEnteroNoDoble(){
        assertEquals(3, Calculadora.dividir(7, 2));
    }

    @Test
    void excepcionDividirEntreCero() {
        assertThrows(ArithmeticException.class, () ->
                Calculadora.dividir(1, 0));
    }

    @Test
    void regresaElElementoEn(){
        assertEquals(20, Calculadora.elementoEn(arr , 1));
    }
    @Test
    void excepcionDeIndiceElementoEn(){
        assertThrows(ArrayIndexOutOfBoundsException.class, () ->
                Calculadora.elementoEn( arr , 7));
    }
    @Test
    void excepcionIlegalEnEdad(){
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () ->
                Calculadora.validarEdad(-3));
        assertEquals("La edad no puede ser negativa: -3", e.getMessage());
    }
    @Test
    void validarEdadNoLanzaExcepcion(){
        assertDoesNotThrow(() -> Calculadora.validarEdad(20));
    }
}
