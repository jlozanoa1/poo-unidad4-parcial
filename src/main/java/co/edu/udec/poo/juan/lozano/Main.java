package co.edu.udec.poo.juan.lozano;

import co.edu.udec.poo.juan.lozano.domain.SistemaVuelos;
import co.edu.udec.poo.juan.lozano.ui.MenuConsola;

public class Main {

    public static void main(String[] args) {
        SistemaVuelos sistema = new SistemaVuelos();
        new MenuConsola(sistema).iniciar();
    }
}
