
package iso2.testing.p1;
import iso2.testing.p1.dominio.CalculadoraAparcamiento;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class CalculadoraAparcamientoPairwiseTest {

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

    static Stream<Arguments> casosPairwise() {

        LocalDateTime[] entradas = {
            null,
            E1,
            E2
        };

        LocalDateTime[] salidas = {
            null,
            E1.minusMinutes(10),
            E1.plusMinutes(15),
            E1.plusMinutes(200),
            E1.plusMinutes(1000),
            E1.plusMinutes(1600),
            E1.plusMinutes(2200),
            E1.minusMinutes(1),
            E1,
            E1.plusMinutes(30),
            E1.plusMinutes(31),
            E1.plusMinutes(429),
            E1.plusMinutes(430),
            E1.plusMinutes(1469),
            E1.plusMinutes(1470),
            E1.plusMinutes(1869),
            E1.plusMinutes(1870),
            E1.plusMinutes(2909),
            E1.plusMinutes(2910),
            E1.minusMinutes(2),
            E1.plusMinutes(1),
            E1.plusMinutes(29),
            E1.plusMinutes(32),
            E1.plusMinutes(428),
            E1.plusMinutes(431),
            E1.plusMinutes(1468),
            E1.plusMinutes(1471),
            E1.plusMinutes(1868),
            E1.plusMinutes(1871),
            E1.plusMinutes(2908),
            E1.plusMinutes(2911),
            E1.minusSeconds(1),
            E1.plusMinutes(30).plusSeconds(59),
            E1.plusMinutes(525600)
        };

        // Resultados esperados de la matriz del
        // apartado 7 del ejercicio teorico.
        // Las columnas corresponden a null, E1 y E2.

        String[][] esperados = {
            {"EXCEP1", "EXCEP1", "EXCEP1"},
            {"EXCEP1", "EXCEP2", "EXCEP2"},
            {"EXCEP1", "0.00", "EXCEP2"},
            {"EXCEP1", "8.50", "EXCEP2"},
            {"EXCEP1", "20.00", "EXCEP2"},
            {"EXCEP1", "26.50", "6.50"},
            {"EXCEP1", "40.00", "20.00"},
            {"EXCEP1", "EXCEP2", "EXCEP2"},
            {"EXCEP1", "0.00", "EXCEP2"},
            {"EXCEP1", "0.00", "EXCEP2"},
            {"EXCEP1", "0.05", "EXCEP2"},
            {"EXCEP1", "19.95", "EXCEP2"},
            {"EXCEP1", "20.00", "EXCEP2"},
            {"EXCEP1", "20.00", "0.00"},
            {"EXCEP1", "20.00", "0.00"},
            {"EXCEP1", "39.95", "19.95"},
            {"EXCEP1", "40.00", "20.00"},
            {"EXCEP1", "40.00", "20.00"},
            {"EXCEP1", "40.00", "20.00"},
            {"EXCEP1", "EXCEP2", "EXCEP2"},
            {"EXCEP1", "0.00", "EXCEP2"},
            {"EXCEP1", "0.00", "EXCEP2"},
            {"EXCEP1", "0.10", "EXCEP2"},
            {"EXCEP1", "19.90", "EXCEP2"},
            {"EXCEP1", "20.00", "EXCEP2"},
            {"EXCEP1", "20.00", "0.00"},
            {"EXCEP1", "20.05", "0.05"},
            {"EXCEP1", "39.90", "19.90"},
            {"EXCEP1", "40.00", "20.00"},
            {"EXCEP1", "40.00", "20.00"},
            {"EXCEP1", "40.05", "20.05"},
            {"EXCEP1", "EXCEP2", "EXCEP2"},
            {"EXCEP1", "0.00", "EXCEP2"},
            {"EXCEP1", "7300.00", "7280.00"}
        };

        List<Arguments> casos = new ArrayList<>();

        int numeroCaso = 1;

        for (int i = 0; i < salidas.length; i++) {

            for (int j = 0; j < entradas.length; j++) {

                casos.add(Arguments.of(
                    String.format("PW%03d", numeroCaso),
                    entradas[j],
                    salidas[i],
                    esperados[i][j]
                ));

                numeroCaso++;
            }
        }

        return casos.stream();
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("casosPairwise")
    void comprobarPairwise(
            String identificador,
            LocalDateTime entrada,
            LocalDateTime salida,
            String esperado) {

        if ("EXCEP1".equals(esperado)) {

            IllegalArgumentException excepcion =
                assertThrows(
                    IllegalArgumentException.class,
                    () -> calculadora.calcularPrecio(
                        entrada, salida)
                );

            assertEquals(
                EXCEP1,
                excepcion.getMessage()
            );

        } else if ("EXCEP2".equals(esperado)) {

            IllegalArgumentException excepcion =
                assertThrows(
                    IllegalArgumentException.class,
                    () -> calculadora.calcularPrecio(
                        entrada, salida)
                );

            assertEquals(
                EXCEP2,
                excepcion.getMessage()
            );

        } else {

            double precioEsperado =
                Double.parseDouble(esperado);

            double resultado =
                calculadora.calcularPrecio(
                    entrada, salida);

            assertEquals(
                precioEsperado,
                resultado,
                0.0001
            );
        }
    }
}
