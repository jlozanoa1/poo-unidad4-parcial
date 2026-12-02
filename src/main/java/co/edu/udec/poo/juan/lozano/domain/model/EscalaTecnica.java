package co.edu.udec.poo.juan.lozano.domain.model;

public class EscalaTecnica {

    private final int orden;
    private final Aeropuerto aeropuerto;

    // Solo ProgramaVuelo puede crear escalas (composición).
    EscalaTecnica(int orden, Aeropuerto aeropuerto) {
        this.orden = orden;
        this.aeropuerto = aeropuerto;
    }

    public int getOrden() {
        return orden;
    }

    public Aeropuerto getAeropuerto() {
        return aeropuerto;
    }

    @Override
    public String toString() {
        return "Escala " + orden + ": " + aeropuerto;
    }
}
