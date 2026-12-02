package co.edu.udec.poo.juan.lozano.domain;

import co.edu.udec.poo.juan.lozano.domain.model.Aerolinea;
import co.edu.udec.poo.juan.lozano.domain.model.Aeropuerto;
import co.edu.udec.poo.juan.lozano.domain.model.EstadoReserva;
import co.edu.udec.poo.juan.lozano.domain.model.ModeloAvion;
import co.edu.udec.poo.juan.lozano.domain.model.Pasajero;
import co.edu.udec.poo.juan.lozano.domain.model.ProgramaVuelo;
import co.edu.udec.poo.juan.lozano.domain.model.Reserva;
import co.edu.udec.poo.juan.lozano.domain.model.Vuelo;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class SistemaVuelos {

    private final Map<String, Aeropuerto> aeropuertos = new LinkedHashMap<>();
    private final Map<String, Aerolinea> aerolineas = new LinkedHashMap<>();
    private final Map<String, ModeloAvion> modelos = new LinkedHashMap<>();
    private final Map<Integer, ProgramaVuelo> programas = new LinkedHashMap<>();
    private final List<Vuelo> vuelos = new ArrayList<>();
    private final Map<String, Pasajero> pasajeros = new LinkedHashMap<>();
    private final Map<String, Reserva> reservas = new LinkedHashMap<>();
    private int consecutivoReserva = 1;

    // ---------- Búsquedas ----------

    private static <K, V> V obtener(Map<K, V> mapa, K clave, String descripcion) {
        V valor = mapa.get(clave);
        if (valor == null) {
            throw new IllegalArgumentException("No existe " + descripcion + ": " + clave + ".");
        }
        return valor;
    }

    public Aeropuerto buscarAeropuerto(String codigo) {
        return obtener(aeropuertos, codigo.trim().toUpperCase(), "el aeropuerto");
    }

    public Aerolinea buscarAerolinea(String nombre) {
        return obtener(aerolineas, nombre.trim().toLowerCase(), "la aerolínea");
    }

    public ModeloAvion buscarModelo(String nombre) {
        return obtener(modelos, nombre.trim().toLowerCase(), "el modelo");
    }

    public ProgramaVuelo buscarPrograma(int numeroVuelo) {
        return obtener(programas, numeroVuelo, "el programa de vuelo");
    }

    public Pasajero buscarPasajero(String documento) {
        return obtener(pasajeros, documento.trim(), "el pasajero con documento");
    }

    public Reserva buscarReserva(String numero) {
        return obtener(reservas, numero.trim().toUpperCase(), "la reserva");
    }

    public Vuelo buscarVuelo(int numeroVuelo, LocalDate fecha) {
        return buscarPrograma(numeroVuelo).getVuelos().stream()
                .filter(v -> v.getFecha().equals(fecha))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "No existe un vuelo " + numeroVuelo + " en la fecha " + fecha + "."));
    }

    // ---------- Registros ----------

    public Aeropuerto registrarAeropuerto(String codigo, String nombre, String ciudad, String pais) {
        Aeropuerto aeropuerto = new Aeropuerto(codigo, nombre, ciudad, pais);
        if (aeropuertos.containsKey(aeropuerto.getCodigo())) {
            throw new IllegalArgumentException("Ya existe un aeropuerto con código " + aeropuerto.getCodigo() + ".");
        }
        aeropuertos.put(aeropuerto.getCodigo(), aeropuerto);
        return aeropuerto;
    }

    public Aerolinea registrarAerolinea(String nombre) {
        Aerolinea aerolinea = new Aerolinea(nombre);
        String clave = aerolinea.getNombre().toLowerCase();
        if (aerolineas.containsKey(clave)) {
            throw new IllegalArgumentException("Ya existe la aerolínea " + aerolinea.getNombre() + ".");
        }
        aerolineas.put(clave, aerolinea);
        return aerolinea;
    }

    public ModeloAvion registrarModelo(String nombre, int capacidad) {
        ModeloAvion modelo = new ModeloAvion(nombre, capacidad);
        String clave = modelo.getNombre().toLowerCase();
        if (modelos.containsKey(clave)) {
            throw new IllegalArgumentException("Ya existe el modelo " + modelo.getNombre() + ".");
        }
        modelos.put(clave, modelo);
        return modelo;
    }

    public void asociarModeloAeropuerto(String codigoAeropuerto, String nombreModelo) {
        buscarAeropuerto(codigoAeropuerto).admitirModelo(buscarModelo(nombreModelo));
    }

    public ProgramaVuelo registrarPrograma(int numeroVuelo, String nombreAerolinea, String codigoOrigen,
                                           String codigoDestino, Set<DayOfWeek> dias,
                                           LocalTime horaSalida, Duration duracion) {
        if (programas.containsKey(numeroVuelo)) {
            throw new IllegalArgumentException("El número de vuelo " + numeroVuelo
                    + " ya existe (debe ser único a nivel mundial).");
        }
        ProgramaVuelo programa = new ProgramaVuelo(numeroVuelo, buscarAerolinea(nombreAerolinea),
                buscarAeropuerto(codigoOrigen), buscarAeropuerto(codigoDestino), dias, horaSalida, duracion);
        programas.put(numeroVuelo, programa);
        return programa;
    }

    public void agregarEscala(int numeroVuelo, String codigoAeropuerto) {
        buscarPrograma(numeroVuelo).agregarEscala(buscarAeropuerto(codigoAeropuerto));
    }

    public Vuelo registrarVuelo(int numeroVuelo, LocalDate fecha, String nombreModelo) {
        ProgramaVuelo programa = buscarPrograma(numeroVuelo);
        ModeloAvion modelo = buscarModelo(nombreModelo);
        boolean existe = programa.getVuelos().stream().anyMatch(v -> v.getFecha().equals(fecha));
        if (existe) {
            throw new IllegalArgumentException("Ya existe el vuelo " + numeroVuelo + " en la fecha " + fecha + ".");
        }
        Vuelo vuelo = new Vuelo(programa, fecha, modelo);
        vuelos.add(vuelo);
        return vuelo;
    }

    public Pasajero registrarPasajero(String nombre, String documento, String contacto, String preferencias) {
        Pasajero pasajero = new Pasajero(nombre, documento, contacto, preferencias);
        if (pasajeros.containsKey(pasajero.getDocumento())) {
            throw new IllegalArgumentException("Ya existe un pasajero con documento " + pasajero.getDocumento() + ".");
        }
        pasajeros.put(pasajero.getDocumento(), pasajero);
        return pasajero;
    }

    // ---------- Reservas ----------

    public Reserva crearReserva(String documento, int numeroVuelo, LocalDate fechaVuelo, String numeroAsiento) {
        Pasajero pasajero = buscarPasajero(documento);
        Vuelo vuelo = buscarVuelo(numeroVuelo, fechaVuelo);
        boolean pidioAsiento = numeroAsiento != null && !numeroAsiento.isBlank();
        if (pidioAsiento && asientoOcupado(vuelo, numeroAsiento.trim())) {
            throw new IllegalArgumentException("El asiento " + numeroAsiento.trim().toUpperCase()
                    + " ya está asignado en este vuelo.");
        }
        String numero = String.format("R-%04d", consecutivoReserva++);
        Reserva reserva = new Reserva(numero, pasajero, vuelo, numeroAsiento);
        if (vuelo.hayDisponibilidad()) {
            reserva.confirmar();
        } // si no hay plazas, queda EN_ESPERA
        reservas.put(numero, reserva);
        return reserva;
    }

    public void cancelarReserva(String numeroReserva) {
        buscarReserva(numeroReserva).cancelar();
    }

    private boolean asientoOcupado(Vuelo vuelo, String asiento) {
        return reservas.values().stream().anyMatch(r ->
                r.getVuelo() == vuelo
                        && r.getEstado() != EstadoReserva.CANCELADA
                        && asiento.equalsIgnoreCase(r.getNumeroAsiento()));
    }

    // ---------- Listados ----------

    public List<Aeropuerto> listarAeropuertos() {
        return List.copyOf(aeropuertos.values());
    }

    public List<Aerolinea> listarAerolineas() {
        return List.copyOf(aerolineas.values());
    }

    public List<ModeloAvion> listarModelos() {
        return List.copyOf(modelos.values());
    }

    public List<ProgramaVuelo> listarProgramas() {
        return List.copyOf(programas.values());
    }

    public List<Vuelo> listarVuelos() {
        return List.copyOf(vuelos);
    }

    public List<Vuelo> listarVuelosDisponibles() {
        return vuelos.stream().filter(Vuelo::hayDisponibilidad).toList();
    }

    public List<Pasajero> listarPasajeros() {
        return List.copyOf(pasajeros.values());
    }

    public List<Reserva> listarReservas() {
        return List.copyOf(reservas.values());
    }
}
