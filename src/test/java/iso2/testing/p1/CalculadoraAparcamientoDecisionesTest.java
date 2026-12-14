
package iso2.testing.p1;
import iso2.testing.p1.dominio.CalculadoraAparcamiento;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

class CalculadoraAparcamientoDecisionesTest {

    private final CalculadoraAparcamiento calculadora =
        new CalculadoraAparcamiento();

    private static final LocalDateTime E1 =
        LocalDateTime.of(2028, 2, 28, 23, 30);

    // CD1: D1 verdadera. D2 no se evalua.
    @Test
    void CD1_salidaNula() {

        IllegalArgumentException excepcion =
            assertThrows(
                IllegalArgumentException.class,
                () -> calculadora.calcularPrecio(E1, null)
            );

        assertEquals(
            "Las fechas no pueden ser nulas",
            excepcion.getMessage()
        );
    }

    // CD2: D1 falsa y D2 verdadera.
    @Test
    void CD2_salidaAnteriorEntrada() {

        IllegalArgumentException excepcion =
            assertThrows(
                IllegalArgumentException.class,
                () -> calculadora.calcularPrecio(
                    E1, E1.minusMinutes(1))
            );

        assertEquals(
            "La salida es anterior a la entrada",
            excepcion.getMessage()
        );
    }

    // CD3: D1 falsa y D2 falsa.
    @Test
    void CD3_fechasValidas() {

        double resultado =
            calculadora.calcularPrecio(
                E1, E1.plusMinutes(31));

        assertEquals(0.05, resultado, 0.0001);
    }
}
