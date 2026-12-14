package iso2.testing.p1.presentacion;

import iso2.testing.p1.dominio.CalculadoraAparcamiento;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;

public class App {

    public static void main(String[] args) {

        Consola consola = new Consola();

        CalculadoraAparcamiento calculadora =
            new CalculadoraAparcamiento();

        try {
            LocalDateTime entrada = consola.leerFecha(
                "Entrada (dd/MM/yyyy HH:mm):");

            LocalDateTime salida = consola.leerFecha(
                "Salida (dd/MM/yyyy HH:mm):");

            double precio =
                calculadora.calcularPrecio(entrada, salida);

            consola.mostrar(
                String.format("Precio: %.2f euros", precio));

        } catch (IllegalArgumentException |
                 DateTimeParseException e) {

            consola.mostrar("Error: " + e.getMessage());
        }
    }
}