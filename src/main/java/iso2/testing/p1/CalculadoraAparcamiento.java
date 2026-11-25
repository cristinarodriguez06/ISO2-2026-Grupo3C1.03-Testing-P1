
package iso2.testing.p1;

import java.time.Duration;
import java.time.LocalDateTime;

public class CalculadoraAparcamiento {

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
            Math.max(0, minutos - 30);

        long dias = minutosFacturables / 1440;
        long resto = minutosFacturables % 1440;

        long centimos = dias * 2000
            + Math.min(resto * 5, 2000);

        return centimos / 100.0;
    }
}