package co.edu.udec.poo.juan.lozano.domain.model;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalTime;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

public class ProgramaVuelo {

    private static final Locale ES = Locale.forLanguageTag("es");

    private final int numeroVuelo;
    private final Aerolinea aerolinea;
    private final Aeropuerto origen;
    private final Aeropuerto destino;
    private final Set<DayOfWeek> diasOperacion;
    private final LocalTime horaSalida;
    private final Duration duracion;
    private final List<EscalaTecnica> escalas = new ArrayList<>();
    private final List<Vuelo> vuelos = new ArrayList<>();

    public ProgramaVuelo(int numeroVuelo, Aerolinea aerolinea, Aeropuerto origen, Aeropuerto destino,
                         Set<DayOfWeek> diasOperacion, LocalTime horaSalida, Duration duracion) {
        if (numeroVuelo <= 0) {
            throw new IllegalArgumentException("El número de vuelo debe ser mayor que cero.");
        }
        if (aerolinea == null || origen == null || destino == null) {
            throw new IllegalArgumentException("Aerolínea, origen y destino son obligatorios.");
        }
        if (origen.equals(destino)) {
            throw new IllegalArgumentException("El origen y el destino deben ser aeropuertos distintos.");
        }
        if (diasOperacion == null || diasOperacion.isEmpty()) {
            throw new IllegalArgumentException("Debe indicar al menos un día de operación.");
        }
        if (horaSalida == null) {
            throw new IllegalArgumentException("La hora de salida es obligatoria.");
        }
        if (duracion == null || duracion.isZero() || duracion.isNegative()) {
            throw new IllegalArgumentException("La duración debe ser mayor que cero.");
        }
        this.numeroVuelo = numeroVuelo;
        this.aerolinea = aerolinea;
        this.origen = origen;
        this.destino = destino;
        this.diasOperacion = EnumSet.copyOf(diasOperacion);
        this.horaSalida = horaSalida;
        this.duracion = duracion;

        aerolinea.agregarPrograma(this);
        origen.registrarSalida(this);
        destino.registrarLlegada(this);
    }

    public void agregarEscala(Aeropuerto aeropuerto) {
        if (aeropuerto == null) {
            throw new IllegalArgumentException("El aeropuerto de la escala es obligatorio.");
        }
        if (aeropuerto.equals(origen) || aeropuerto.equals(destino)) {
            throw new IllegalArgumentException("Una escala no puede ser el origen ni el destino.");
        }
        escalas.add(new EscalaTecnica(escalas.size() + 1, aeropuerto));
    }

    public int cantidadEscalas() {
        return escalas.size();
    }

    public boolean tieneEscalas() {
        return !escalas.isEmpty();
    }

    public boolean operaEn(DayOfWeek dia) {
        return diasOperacion.contains(dia);
    }

    public boolean esInternacional() {
        return origen.esInternacionalRespecto(destino);
    }

    public String diasEnTexto() {
        return diasOperacion.stream()
                .map(d -> d.getDisplayName(TextStyle.FULL, ES))
                .collect(Collectors.joining(", "));
    }

    void registrarVuelo(Vuelo vuelo) {
        vuelos.add(vuelo);
    }

    public int getNumeroVuelo() {
        return numeroVuelo;
    }

    public Aerolinea getAerolinea() {
        return aerolinea;
    }

    public Aeropuerto getOrigen() {
        return origen;
    }

    public Aeropuerto getDestino() {
        return destino;
    }

    public Set<DayOfWeek> getDiasOperacion() {
        return Collections.unmodifiableSet(diasOperacion);
    }

    public LocalTime getHoraSalida() {
        return horaSalida;
    }

    public Duration getDuracion() {
        return duracion;
    }

    public List<EscalaTecnica> getEscalas() {
        return Collections.unmodifiableList(escalas);
    }

    public List<Vuelo> getVuelos() {
        return Collections.unmodifiableList(vuelos);
    }

    @Override
    public String toString() {
        return "Programa " + numeroVuelo + " | " + aerolinea.getNombre() + " | "
                + origen.getCodigo() + " -> " + destino.getCodigo() + " | " + diasEnTexto();
    }
}
