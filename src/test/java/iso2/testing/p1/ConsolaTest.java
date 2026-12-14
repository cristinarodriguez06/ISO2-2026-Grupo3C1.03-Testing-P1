
package iso2.testing.p1;
import iso2.testing.p1.presentacion.Consola;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class ConsolaTest {

    private InputStream entradaOriginal;
    private PrintStream salidaOriginal;
    private ByteArrayOutputStream salidaCapturada;

    @BeforeEach
    void prepararConsola() {

        entradaOriginal = System.in;
        salidaOriginal = System.out;

        salidaCapturada = new ByteArrayOutputStream();

        System.setOut(new PrintStream(
            salidaCapturada, true, StandardCharsets.UTF_8));
    }

    @AfterEach
    void restaurarConsola() {

        System.setIn(entradaOriginal);
        System.setOut(salidaOriginal);
    }

    private Consola crearConsola(String entrada) {

        System.setIn(new ByteArrayInputStream(
            (entrada + "\n").getBytes(StandardCharsets.UTF_8)
        ));

        return new Consola();
    }

    // Fecha valida en un anio bisiesto.
    @Test
    void leerFechaValida() {

        Consola consola =
            crearConsola("29/02/2028 12:00");

        LocalDateTime resultado =
            consola.leerFecha("Introduce una fecha:");

        LocalDateTime esperado =
            LocalDateTime.of(2028, 2, 29, 12, 0);

        assertEquals(esperado, resultado);

        assertTrue(
            salidaCapturada.toString(StandardCharsets.UTF_8)
                .contains("Introduce una fecha:")
        );
    }

    // Fechas incorrectas del anexo.
    @ParameterizedTest
    @ValueSource(strings = {
        "29/02/2027 12:00",
        "31/04/2028 12:00",
        "28/02/2028 24:00",
        ""
    })
    void leerFechaInvalida(String fecha) {

        Consola consola = crearConsola(fecha);

        assertThrows(
            DateTimeParseException.class,
            () -> consola.leerFecha("Introduce una fecha:")
        );
    }

    // Comprobacion de la impresion de mensajes.
    @Test
    void mostrarMensaje() {

        Consola consola = crearConsola("");

        consola.mostrar("Mensaje de prueba");

        assertEquals(
            "Mensaje de prueba" + System.lineSeparator(),
            salidaCapturada.toString(StandardCharsets.UTF_8)
        );
    }
}
