package co.edu.udec.poo.juan.lozano.domain.model;

public class ModeloAvion {

    private final String nombre;
    private final int capacidad;

    public ModeloAvion(String nombre, int capacidad) {
        this.nombre = Validaciones.texto(nombre, "El nombre del modelo");
        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor que cero.");
        }
        this.capacidad = capacidad;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCapacidad() {
        return capacidad;
    }

    @Override
    public String toString() {
        return nombre + " (" + capacidad + " plazas)";
    }
}
