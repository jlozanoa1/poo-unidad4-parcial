package co.edu.udec.poo.juan.lozano.domain;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.TemporalAdjusters;
import java.util.EnumSet;

/** Carga el ejemplo del enunciado: vuelo 555 de Iberia Madrid - Sydney con tres escalas. */
public final class DatosEjemplo {

    private DatosEjemplo() {
    }

    public static void cargar(SistemaVuelos sistema) {
        sistema.registrarAeropuerto("MAD", "Barajas", "Madrid", "España");
        sistema.registrarAeropuerto("GRU", "Los Pradiños", "Sao Paulo", "Brasil");
        sistema.registrarAeropuerto("SCL", "El Emperador", "Santiago", "Chile");
        sistema.registrarAeropuerto("AKL", "Saint Kitts", "Auckland", "Nueva Zelanda");
        sistema.registrarAeropuerto("SYD", "Caudell", "Sydney", "Australia");

        sistema.registrarAerolinea("Iberia");
        sistema.registrarModelo("Airbus A350", 300);
        for (String codigo : new String[]{"MAD", "GRU", "SCL", "AKL", "SYD"}) {
            sistema.asociarModeloAeropuerto(codigo, "Airbus A350");
        }

        sistema.registrarPrograma(555, "Iberia", "MAD", "SYD",
                EnumSet.of(DayOfWeek.MONDAY, DayOfWeek.THURSDAY),
                LocalTime.of(22, 30), Duration.ofHours(30));
        sistema.agregarEscala(555, "GRU");
        sistema.agregarEscala(555, "SCL");
        sistema.agregarEscala(555, "AKL");

        LocalDate proximoLunes = LocalDate.now().with(TemporalAdjusters.next(DayOfWeek.MONDAY));
        sistema.registrarVuelo(555, proximoLunes, "Airbus A350");

        sistema.registrarPasajero("Ana Gómez", "CC-1001", "ana@correo.com", "Comida vegetariana");
        sistema.crearReserva("CC-1001", 555, proximoLunes, "12A");
    }
}
