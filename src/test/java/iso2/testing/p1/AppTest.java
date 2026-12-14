
package iso2.testing.p1;
import iso2.testing.p1.presentacion.App;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

class AppTest {

    private InputStream entradaOriginal;
    private PrintStream salidaOriginal;
    private ByteArrayOutputStream salidaCapturada;
    private Locale localeOriginal;

    @BeforeEach
    void prepararAplicacion() {

        entradaOriginal = System.in;
        salidaOriginal = System.out;
        localeOriginal = Locale.getDefault(Locale.Category.FORMAT);

        Locale.setDefault(Locale.Category.FORMAT, Locale.US);

        salidaCapturada = new ByteArrayOutputStream();

        System.setOut(new PrintStream(
            salidaCapturada, true, StandardCharsets.UTF_8));
    }

    @AfterEach
    void restaurarAplicacion() {

        System.setIn(entradaOriginal);
        System.setOut(salidaOriginal);

        Locale.setDefault(
            Locale.Category.FORMAT, localeOriginal);
    }

    private String ejecutarAplicacion(String datos) {

        System.setIn(new ByteArrayInputStream(
            datos.getBytes(StandardCharsets.UTF_8)
        ));

        App.main(new String[0]);

        return salidaCapturada.toString(StandardCharsets.UTF_8);
    }

    // Caso valido
    @Test
    void calcularPrecioCorrectamente() {

        String resultado = ejecutarAplicacion(
            "28/02/2028 23:30\n" +
            "29/02/2028 00:01\n"
        );

        assertTrue(
            resultado.contains("Precio: 0.05 euros")
        );

        assertFalse(resultado.contains("Error:"));
    }

    // Caso incorrecto: salida anterior a entrada.
    @Test
    void mostrarErrorSalidaAnterior() {

        String resultado = ejecutarAplicacion(
            "28/02/2028 23:30\n" +
            "28/02/2028 23:29\n"
        );

        assertTrue(resultado.contains(
            "Error: La salida es anterior a la entrada"
        ));

        assertFalse(resultado.contains("Precio:"));
    }

    // Caso incorrecto: formato de fecha invalido.
    @Test
    void mostrarErrorFormatoInvalido() {

        String resultado = ejecutarAplicacion(
            "fecha incorrecta\n"
        );

        assertTrue(resultado.contains("Error:"));

        assertFalse(resultado.contains("Precio:"));
    }
}
