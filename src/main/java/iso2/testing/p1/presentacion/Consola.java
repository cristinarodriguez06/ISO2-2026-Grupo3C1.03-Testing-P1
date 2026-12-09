package iso2.testing.p1.presentacion;

import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

public class Consola {

    private final Scanner scanner = new Scanner(System.in);

    private final DateTimeFormatter formato =
        DateTimeFormatter.ofPattern("dd/MM/uuuu HH:mm")
            .withResolverStyle(ResolverStyle.STRICT);

    public LocalDateTime leerFecha(String mensaje) {

        System.out.println(mensaje);

        return LocalDateTime.parse(
            scanner.nextLine(), formato);
    }

    public void mostrar(String mensaje) {

        System.out.println(mensaje);
    }
}
