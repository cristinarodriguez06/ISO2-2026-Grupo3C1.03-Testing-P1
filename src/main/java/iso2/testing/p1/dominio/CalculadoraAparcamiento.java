
package iso2.testing.p1.dominio;

import java.time.Duration;
import java.time.LocalDateTime;

public class CalculadoraAparcamiento {

    private static final int MINUTOS_GRATIS = 30;
    private static final int MINUTOS_DIA = 1440;
    private static final int PRECIO_MINUTO_CENTIMOS = 5;
    private static final int MAXIMO_DIARIO_CENTIMOS = 2000;

    public double calcularPrecio(
            LocalDateTime entrada,
            LocalDateTime salida) {

        if (entrada == null || salida == null) {
            throw new IllegalArgumentException(
                "Las fechas no pueden ser nulas");
        }

        if (salida.isBefore(entrada)) {
            throw new IllegalArgumentException(
                "La salida es anterior a la entrada");
        }

        long minutos =
            Duration.between(entrada, salida).toMinutes();

        long minutosFacturables =
            Math.max(0, minutos - MINUTOS_GRATIS);

        long dias = minutosFacturables / MINUTOS_DIA;
        long resto = minutosFacturables % MINUTOS_DIA;

        long centimos = dias * MAXIMO_DIARIO_CENTIMOS
            + Math.min(resto * PRECIO_MINUTO_CENTIMOS,
                       MAXIMO_DIARIO_CENTIMOS);

        return centimos / 100.0;
    }
}
