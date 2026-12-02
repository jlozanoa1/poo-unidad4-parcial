package co.edu.udec.poo.juan.lozano.domain.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Aerolinea {

    private final String nombre;
    private final List<ProgramaVuelo> programas = new ArrayList<>();

    public Aerolinea(String nombre) {
        this.nombre = Validaciones.texto(nombre, "El nombre de la aerolínea");
    }

    public String getNombre() {
        return nombre;
    }

    public List<ProgramaVuelo> obtenerProgramas() {
        return Collections.unmodifiableList(programas);
    }

    void agregarPrograma(ProgramaVuelo programa) {
        programas.add(programa);
    }

    @Override
    public String toString() {
        return nombre;
    }
}
