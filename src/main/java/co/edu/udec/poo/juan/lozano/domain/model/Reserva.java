package co.edu.udec.poo.juan.lozano.domain.model;

import java.time.LocalDate;

public class Reserva {

    private final String numeroReserva;
    private final Pasajero pasajero;
    private final LocalDate fechaReserva;
    private Vuelo vuelo;
    private String numeroAsiento; // opcional (0..1)
    private EstadoReserva estado;

    public Reserva(String numeroReserva, Pasajero pasajero, Vuelo vuelo, String numeroAsiento) {
        this.numeroReserva = Validaciones.texto(numeroReserva, "El número de reserva");
        if (pasajero == null || vuelo == null) {
            throw new IllegalArgumentException("Pasajero y vuelo son obligatorios.");
        }
        this.pasajero = pasajero;
        this.vuelo = vuelo;
        this.numeroAsiento = normalizarAsiento(numeroAsiento);
        this.fechaReserva = LocalDate.now();
        this.estado = EstadoReserva.EN_ESPERA;
        pasajero.agregarReserva(this);
    }

    public void confirmar() {
        if (estado != EstadoReserva.EN_ESPERA) {
            throw new IllegalStateException("Solo se puede confirmar una reserva en espera.");
        }
        vuelo.reservarPlaza();
        estado = EstadoReserva.CONFIRMADA;
    }

    public void cancelar() {
        if (estado == EstadoReserva.CANCELADA) {
            throw new IllegalStateException("La reserva ya está cancelada.");
        }
        if (estado == EstadoReserva.CONFIRMADA) {
            vuelo.liberarPlaza();
        }
        estado = EstadoReserva.CANCELADA;
    }

    public void modificar(Vuelo nuevoVuelo, String nuevoAsiento) {
        if (estado == EstadoReserva.CANCELADA) {
            throw new IllegalStateException("No se puede modificar una reserva cancelada.");
        }
        if (nuevoVuelo == null) {
            throw new IllegalArgumentException("El vuelo es obligatorio.");
        }
        if (nuevoVuelo != vuelo && estado == EstadoReserva.CONFIRMADA) {
            nuevoVuelo.reservarPlaza(); // si falla, no se cambia nada
            vuelo.liberarPlaza();
        }
        this.vuelo = nuevoVuelo;
        this.numeroAsiento = normalizarAsiento(nuevoAsiento);
    }

    private static String normalizarAsiento(String asiento) {
        return (asiento == null || asiento.isBlank()) ? null : asiento.trim().toUpperCase();
    }

    public String getNumeroReserva() {
        return numeroReserva;
    }

    public Pasajero getPasajero() {
        return pasajero;
    }

    public Vuelo getVuelo() {
        return vuelo;
    }

    public LocalDate getFechaReserva() {
        return fechaReserva;
    }

    public String getNumeroAsiento() {
        return numeroAsiento;
    }

    public EstadoReserva getEstado() {
        return estado;
    }

    @Override
    public String toString() {
        return numeroReserva + " | " + pasajero.getNombre() + " | vuelo "
                + vuelo.getPrograma().getNumeroVuelo() + " (" + vuelo.getFecha() + ") | asiento: "
                + (numeroAsiento == null ? "sin asignar" : numeroAsiento) + " | " + estado;
    }
}
