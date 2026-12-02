package co.edu.udec.poo.juan.lozano.domain.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Aeropuerto {

    private final String codigo;
    private final String nombre;
    private final String ciudad;
    private final String pais;
    private final List<ProgramaVuelo> programasSalida = new ArrayList<>();
    private final List<ProgramaVuelo> programasLlegada = new ArrayList<>();
    private final List<ModeloAvion> modelosAdmitidos = new ArrayList<>();

    public Aeropuerto(String codigo, String nombre, String ciudad, String pais) {
        this.codigo = Validaciones.texto(codigo, "El código").toUpperCase();
        this.nombre = Validaciones.texto(nombre, "El nombre");
        this.ciudad = Validaciones.texto(ciudad, "La ciudad");
        this.pais = Validaciones.texto(pais, "El país");
    }

    public boolean esInternacionalRespecto(Aeropuerto otro) {
        return !pais.equalsIgnoreCase(otro.pais);
    }

    public List<ProgramaVuelo> obtenerProgramasDeSalida() {
        return Collections.unmodifiableList(programasSalida);
    }

    public List<ProgramaVuelo> obtenerProgramasDeLlegada() {
        return Collections.unmodifiableList(programasLlegada);
    }

    public void admitirModelo(ModeloAvion modelo) {
        if (modelo == null) {
            throw new IllegalArgumentException("El modelo es obligatorio.");
        }
        if (!modelosAdmitidos.contains(modelo)) {
            modelosAdmitidos.add(modelo);
        }
    }

    public boolean admiteModelo(ModeloAvion modelo) {
        return modelosAdmitidos.contains(modelo);
    }

    public List<ModeloAvion> getModelosAdmitidos() {
        return Collections.unmodifiableList(modelosAdmitidos);
    }

    void registrarSalida(ProgramaVuelo programa) {
        programasSalida.add(programa);
    }

    void registrarLlegada(ProgramaVuelo programa) {
        programasLlegada.add(programa);
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getPais() {
        return pais;
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " (" + ciudad + ", " + pais + ")";
    }
}
