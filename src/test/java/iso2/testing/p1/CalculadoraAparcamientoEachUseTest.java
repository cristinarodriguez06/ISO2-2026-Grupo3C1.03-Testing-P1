package iso2.testing.p1;
import iso2.testing.p1.dominio.CalculadoraAparcamiento;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDateTime;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class CalculadoraAparcamientoEachUseTest {

    private final CalculadoraAparcamiento calculadora =
        new CalculadoraAparcamiento();

    private static final LocalDateTime E1 =
        LocalDateTime.of(2028, 2, 28, 23, 30);

    private static final LocalDateTime E2 =
        LocalDateTime.of(2028, 2, 29, 23, 30);

    private static final String EXCEP1 =
        "Las fechas no pueden ser nulas";

    private static final String EXCEP2 =
        "La salida es anterior a la entrada";

    static Stream<Arguments> casosEachUse() {

        return Stream.of(

            Arguments.of("EU01", E1, null,
                null, EXCEP1),

            Arguments.of("EU02", E1, E1.minusMinutes(10),
                null, EXCEP2),

            Arguments.of("EU03", E1, E1.plusMinutes(15),
                0.00, null),

            Arguments.of("EU04", E1, E1.plusMinutes(200),
                8.50, null),

            Arguments.of("EU05", E1, E1.plusMinutes(1000),
                20.00, null),

            Arguments.of("EU06", E2, E1.plusMinutes(1600),
                6.50, null),

            Arguments.of("EU07", E1, E1.plusMinutes(2200),
                40.00, null),

            Arguments.of("EU08", E1, E1.minusMinutes(1),
                null, EXCEP2),

            Arguments.of("EU09", E1, E1,
                0.00, null),

            Arguments.of("EU10", E1, E1.plusMinutes(30),
                0.00, null),

            Arguments.of("EU11", E1, E1.plusMinutes(31),
                0.05, null),

            Arguments.of("EU12", E1, E1.plusMinutes(429),
                19.95, null),

            Arguments.of("EU13", E1, E1.plusMinutes(430),
                20.00, null),

            Arguments.of("EU14", E1, E1.plusMinutes(1469),
                20.00, null),

            Arguments.of("EU15", E1, E1.plusMinutes(1470),
                20.00, null),

            Arguments.of("EU16", E1, E1.plusMinutes(1869),
                39.95, null),

            Arguments.of("EU17", E1, E1.plusMinutes(1870),
                40.00, null),

            Arguments.of("EU18", E1, E1.plusMinutes(2909),
                40.00, null),

            Arguments.of("EU19", E1, E1.plusMinutes(2910),
                40.00, null),

            Arguments.of("EU20", null, E1.minusMinutes(2),
                null, EXCEP1),

            Arguments.of("EU21", E1, E1.plusMinutes(1),
                0.00, null),

            Arguments.of("EU22", E1, E1.plusMinutes(29),
                0.00, null),

            Arguments.of("EU23", E1, E1.plusMinutes(32),
                0.10, null),

            Arguments.of("EU24", E1, E1.plusMinutes(428),
                19.90, null),

            Arguments.of("EU25", E1, E1.plusMinutes(431),
                20.00, null),

            Arguments.of("EU26", E1, E1.plusMinutes(1468),
                20.00, null),

            Arguments.of("EU27", E1, E1.plusMinutes(1471),
                20.05, null),

            Arguments.of("EU28", E1, E1.plusMinutes(1868),
                39.90, null),

            Arguments.of("EU29", E1, E1.plusMinutes(1871),
                40.00, null),

            Arguments.of("EU30", E1, E1.plusMinutes(2908),
                40.00, null),

            Arguments.of("EU31", E1, E1.plusMinutes(2911),
                40.05, null),

            Arguments.of("EU32", E1, E1.minusSeconds(1),
                null, EXCEP2),

            Arguments.of("EU33", E1,
                E1.plusMinutes(30).plusSeconds(59),
                0.00, null),

            Arguments.of("EU34", E1, E1.plusMinutes(525600),
                7300.00, null)
        );
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("casosEachUse")
    void comprobarEachUse(
            String identificador,
            LocalDateTime entrada,
            LocalDateTime salida,
            Double precioEsperado,
            String errorEsperado) {

        if (errorEsperado != null) {

            IllegalArgumentException excepcion =
                assertThrows(
                    IllegalArgumentException.class,
                    () -> calculadora.calcularPrecio(
                        entrada, salida)
                );

            assertEquals(
                errorEsperado,
                excepcion.getMessage()
            );

        } else {

            double resultado =
                calculadora.calcularPrecio(entrada, salida);

            assertEquals(
                precioEsperado,
                resultado,
                0.0001
            );
        }
    }
}