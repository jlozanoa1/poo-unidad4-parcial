package co.edu.udec.poo.juan.lozano.domain.model;

import java.time.LocalDate;

public class Vuelo {

    private final ProgramaVuelo programa;
    private final LocalDate fecha;
    private final ModeloAvion modelo;
    private int plazasVacias;

    public Vuelo(ProgramaVuelo programa, LocalDate fecha, ModeloAvion modelo) {
        if (programa == null || fecha == null || modelo == null) {
            throw new IllegalArgumentException("Programa, fecha y modelo son obligatorios.");
        }
        if (!programa.operaEn(fecha.getDayOfWeek())) {
            throw new IllegalArgumentException("El programa " + programa.getNumeroVuelo()
                    + " solo opera: " + programa.diasEnTexto() + ".");
        }
        if (!programa.getOrigen().admiteModelo(modelo) || !programa.getDestino().admiteModelo(modelo)) {
            throw new IllegalArgumentException("El modelo " + modelo.getNombre()
                    + " no está admitido en el aeropuerto de origen o de destino.");
        }
        this.programa = programa;
        this.fecha = fecha;
        this.modelo = modelo;
        this.plazasVacias = modelo.getCapacidad();
        programa.registrarVuelo(this);
    }

    public boolean hayDisponibilidad() {
        return plazasVacias > 0;
    }

    public void reservarPlaza() {
        if (!hayDisponibilidad()) {
            throw new IllegalStateException("No hay plazas disponibles en este vuelo.");
        }
        plazasVacias--;
    }

    public void liberarPlaza() {
        if (plazasVacias >= modelo.getCapacidad()) {
            throw new IllegalStateException("No hay plazas ocupadas que liberar.");
        }
        plazasVacias++;
    }

    public int plazasOcupadas() {
        return modelo.getCapacidad() - plazasVacias;
    }

    public ProgramaVuelo getPrograma() {
        return programa;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public ModeloAvion getModelo() {
        return modelo;
    }

    public int getPlazasVacias() {
        return plazasVacias;
    }

    @Override
    public String toString() {
        return "Vuelo " + programa.getNumeroVuelo() + " del " + fecha + " | " + modelo.getNombre()
                + " | plazas vacías: " + plazasVacias + "/" + modelo.getCapacidad();
    }
}
