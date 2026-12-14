# ISO2-2026-Grupo3C1.03-Testing-P1

## Problema 1: Sistema de aparcamiento
**Grupo:** 3C1.03

## Descripción
Aplicación Java que calcula el coste total de una estancia en un aparcamiento a partir de la fecha y hora de entrada y salida.

## Reglas de negocio

- Los primeros 30 minutos son gratuitos.
- Los minutos adicionales tienen un coste de 0,05 €.
- El importe máximo por bloque diario facturable es de 20 €.
- No se permiten fechas nulas.
- La fecha de salida no puede ser anterior a la fecha de entrada.

## Arquitectura

- `/dominio/CalculadoraAparcamiento.java`: lógica de negocio, validación de fechas y cálculo del importe. 
- `presentacion/Consola.java`: lectura de datos por teclado y escritura en pantalla.
- `presentacion/App.java`: coordinación del programa y gestión de excepciones.

## Decisiones de diseño

- Se utiliza LocalDateTime para representar las fechas de entrada y salida.
- Los primeros 30 minutos gratuitos se aplican una sola vez por estancia.
- El máximo diario se aplica sobre bloques de 1440 minutos facturables, después de descontar los primeros 30 minutos.
- Se contabilizan minutos completos.
- Los cálculos monetarios se realizan internamente en céntimos para evitar errores de precisión durante el cálculo.
- Se utilizan constantes para definir las tarifas.
- Se realiza una validación estricta del formato y la validez de las fechas introducidas.
- La lógica de negocio está desacoplada de la interfaz de usuario para facilitar la mantenibilidad y la testabilidad.

## Compilación

`mvn clean compile`

## Ejecución

`java -cp target/classes iso2.testing.p1.presentacion.App`

## Integrantes de la pareja de implementación

Lucía Villoldo Jiménez
Celia Zarcero de la Morena

## Control de versiones

La implementación del programa se realiza en la rama `develop`.
