# Sistema de Control de Vuelos

Taller de Programación Orientada a Objetos (Java 17 + Maven). Los datos se guardan en memoria.

## Estructura

- `domain.model`: Aeropuerto, Aerolinea, ModeloAvion, ProgramaVuelo, EscalaTecnica, Vuelo, Pasajero, Reserva, EstadoReserva
- `domain`: SistemaVuelos (reglas globales y almacenamiento) y DatosEjemplo
- `ui`: MenuConsola (CLI)

## Ejecutar

    mvn -q compile exec:java

Use la opción 18 del menú para cargar el ejemplo del vuelo 555 de Iberia.
