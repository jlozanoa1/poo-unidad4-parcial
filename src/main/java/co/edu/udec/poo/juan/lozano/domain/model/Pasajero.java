package co.edu.udec.poo.juan.lozano.domain.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pasajero {

    private final String nombre;
    private final String documento;
    private final String contacto;
    private final String preferencias;
    private final List<Reserva> reservas = new ArrayList<>();

    public Pasajero(String nombre, String documento, String contacto, String preferencias) {
        this.nombre = Validaciones.texto(nombre, "El nombre");
        this.documento = Validaciones.texto(documento, "El documento");
        this.contacto = Validaciones.texto(contacto, "El contacto");
        this.preferencias = preferencias == null ? "" : preferencias.trim();
    }

    public List<Reserva> obtenerHistorialReservas() {
        return Collections.unmodifiableList(reservas);
    }

    void agregarReserva(Reserva reserva) {
        reservas.add(reserva);
    }

    public String getNombre() {
        return nombre;
    }

    public String getDocumento() {
        return documento;
    }

    public String getContacto() {
        return contacto;
    }

    public String getPreferencias() {
        return preferencias;
    }

    @Override
    public String toString() {
        return nombre + " (" + documento + ") | " + contacto
                + (preferencias.isEmpty() ? "" : " | preferencias: " + preferencias);
    }
}
