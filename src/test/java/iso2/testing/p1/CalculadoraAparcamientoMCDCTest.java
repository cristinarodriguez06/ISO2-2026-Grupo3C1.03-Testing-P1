
package iso2.testing.p1;
import iso2.testing.p1.dominio.CalculadoraAparcamiento;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

class CalculadoraAparcamientoMCDCTest {

    private final CalculadoraAparcamiento calculadora =
        new CalculadoraAparcamiento();

    private static final LocalDateTime E1 =
        LocalDateTime.of(2028, 2, 28, 23, 30);

    private static final LocalDateTime S1 =
        E1.plusMinutes(31);

    // M1: A = 0, B = 0, C = 0.
    @Test
    void M1_fechasValidas() {

        double resultado =
            calculadora.calcularPrecio(E1, S1);

        assertEquals(0.05, resultado, 0.0001);
    }

    // M2: A = 1, B = 0.
    @Test
    void M2_entradaNula() {

        IllegalArgumentException excepcion =
            assertThrows(
                IllegalArgumentException.class,
                () -> calculadora.calcularPrecio(null, S1)
            );

        assertEquals(
            "Las fechas no pueden ser nulas",
            excepcion.getMessage()
        );
    }

    // M3: A = 0, B = 1.
    @Test
    void M3_salidaNula() {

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

    // M4: A = 0, B = 0, C = 1.
    @Test
    void M4_salidaAnteriorEntrada() {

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
}
