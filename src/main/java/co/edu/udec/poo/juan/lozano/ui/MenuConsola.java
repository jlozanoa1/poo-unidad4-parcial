package co.edu.udec.poo.juan.lozano.ui;

import co.edu.udec.poo.juan.lozano.domain.DatosEjemplo;
import co.edu.udec.poo.juan.lozano.domain.SistemaVuelos;
import co.edu.udec.poo.juan.lozano.domain.model.Aeropuerto;
import co.edu.udec.poo.juan.lozano.domain.model.EscalaTecnica;
import co.edu.udec.poo.juan.lozano.domain.model.Pasajero;
import co.edu.udec.poo.juan.lozano.domain.model.ProgramaVuelo;
import co.edu.udec.poo.juan.lozano.domain.model.Reserva;

import java.time.DateTimeException;
import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.Collection;
import java.util.EnumSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.Set;

public class MenuConsola {

    private final SistemaVuelos sistema;
    private final Scanner in = new Scanner(System.in);

    public MenuConsola(SistemaVuelos sistema) {
        this.sistema = sistema;
    }

    public void iniciar() {
        boolean salir = false;
        while (!salir) {
            mostrarMenu();
            try {
                int opcion = leerEntero("Opción");
                switch (opcion) {
                    case 1 -> registrarAeropuerto();
                    case 2 -> registrarAerolinea();
                    case 3 -> registrarModelo();
                    case 4 -> asociarModelo();
                    case 5 -> crearPrograma();
                    case 6 -> agregarEscala();
                    case 7 -> crearVuelo();
                    case 8 -> registrarPasajero();
                    case 9 -> crearReserva();
                    case 10 -> cancelarReserva();
                    case 11 -> listarAeropuertos();
                    case 12 -> imprimir("Aerolíneas", sistema.listarAerolineas());
                    case 13 -> imprimir("Modelos de avión", sistema.listarModelos());
                    case 14 -> listarProgramas();
                    case 15 -> imprimir("Vuelos", sistema.listarVuelos());
                    case 16 -> listarPasajeros();
                    case 17 -> imprimir("Reservas", sistema.listarReservas());
                    case 18 -> {
                        DatosEjemplo.cargar(sistema);
                        System.out.println("Datos de ejemplo cargados.");
                    }
                    case 0 -> salir = true;
                    default -> System.out.println("Opción no válida.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (NoSuchElementException e) {
                salir = true; // fin de la entrada estándar
            }
        }
        System.out.println("Hasta pronto.");
    }

    private void mostrarMenu() {
        System.out.println();
        System.out.println("===== CONTROL DE VUELOS =====");
        System.out.println(" 1. Registrar aeropuerto");
        System.out.println(" 2. Registrar aerolínea");
        System.out.println(" 3. Registrar modelo de avión");
        System.out.println(" 4. Asociar modelo a aeropuerto");
        System.out.println(" 5. Crear programa de vuelo");
        System.out.println(" 6. Agregar escala técnica a un programa");
        System.out.println(" 7. Crear vuelo (programa + fecha + modelo)");
        System.out.println(" 8. Registrar pasajero");
        System.out.println(" 9. Crear reserva");
        System.out.println("10. Cancelar reserva");
        System.out.println("11. Listar aeropuertos");
        System.out.println("12. Listar aerolíneas");
        System.out.println("13. Listar modelos de avión");
        System.out.println("14. Listar programas de vuelo");
        System.out.println("15. Listar vuelos");
        System.out.println("16. Listar pasajeros e historial");
        System.out.println("17. Listar reservas");
        System.out.println("18. Cargar datos de ejemplo");
        System.out.println(" 0. Salir");
    }

    // ---------- Acciones ----------

    private void registrarAeropuerto() {
        String codigo = leerTexto("Código");
        String nombre = leerTexto("Nombre");
        String ciudad = leerTexto("Ciudad");
        String pais = leerTexto("País");
        System.out.println("Registrado: " + sistema.registrarAeropuerto(codigo, nombre, ciudad, pais));
    }

    private void registrarAerolinea() {
        System.out.println("Registrada: " + sistema.registrarAerolinea(leerTexto("Nombre de la aerolínea")));
    }

    private void registrarModelo() {
        String nombre = leerTexto("Nombre del modelo");
        int capacidad = leerEntero("Capacidad (plazas)");
        System.out.println("Registrado: " + sistema.registrarModelo(nombre, capacidad));
    }

    private void asociarModelo() {
        String codigo = leerTexto("Código del aeropuerto");
        String modelo = leerTexto("Nombre del modelo");
        sistema.asociarModeloAeropuerto(codigo, modelo);
        System.out.println("Modelo asociado al aeropuerto.");
    }

    private void crearPrograma() {
        int numero = leerEntero("Número de vuelo");
        String aerolinea = leerTexto("Aerolínea");
        String origen = leerTexto("Código del aeropuerto de origen");
        String destino = leerTexto("Código del aeropuerto de destino");
        Set<DayOfWeek> dias = leerDias();
        LocalTime hora = leerHora("Hora de salida (HH:mm)");
        Duration duracion = Duration.ofMinutes(leerEntero("Duración en minutos"));
        System.out.println("Creado: " + sistema.registrarPrograma(numero, aerolinea, origen, destino, dias, hora, duracion));
    }

    private void agregarEscala() {
        int numero = leerEntero("Número de vuelo del programa");
        String codigo = leerTexto("Código del aeropuerto de la escala");
        sistema.agregarEscala(numero, codigo);
        System.out.println("Escala agregada. Total de escalas: " + sistema.buscarPrograma(numero).cantidadEscalas());
    }

    private void crearVuelo() {
        int numero = leerEntero("Número de vuelo del programa");
        LocalDate fecha = leerFecha("Fecha (AAAA-MM-DD)");
        String modelo = leerTexto("Nombre del modelo de avión");
        System.out.println("Creado: " + sistema.registrarVuelo(numero, fecha, modelo));
    }

    private void registrarPasajero() {
        String nombre = leerTexto("Nombre");
        String documento = leerTexto("Documento (pasaporte o ID)");
        String contacto = leerTexto("Contacto");
        String preferencias = leerTexto("Preferencias (opcional)");
        System.out.println("Registrado: " + sistema.registrarPasajero(nombre, documento, contacto, preferencias));
    }

    private void crearReserva() {
        String documento = leerTexto("Documento del pasajero");
        int numero = leerEntero("Número de vuelo");
        LocalDate fecha = leerFecha("Fecha del vuelo (AAAA-MM-DD)");
        String asiento = leerTexto("Asiento (opcional, Enter para omitir)");
        System.out.println("Creada: " + sistema.crearReserva(documento, numero, fecha, asiento));
    }

    private void cancelarReserva() {
        String numero = leerTexto("Número de reserva (ej. R-0001)");
        sistema.cancelarReserva(numero);
        System.out.println("Reserva cancelada: " + sistema.buscarReserva(numero));
    }

    // ---------- Consultas ----------

    private void listarAeropuertos() {
        System.out.println("--- Aeropuertos ---");
        List<Aeropuerto> lista = sistema.listarAeropuertos();
        if (lista.isEmpty()) {
            System.out.println("(sin registros)");
        }
        for (Aeropuerto a : lista) {
            System.out.println(" - " + a);
            System.out.println("     Modelos admitidos: " + a.getModelosAdmitidos());
        }
    }

    private void listarProgramas() {
        System.out.println("--- Programas de vuelo ---");
        List<ProgramaVuelo> lista = sistema.listarProgramas();
        if (lista.isEmpty()) {
            System.out.println("(sin registros)");
        }
        for (ProgramaVuelo p : lista) {
            System.out.println(" - " + p);
            System.out.println("     Salida " + p.getHoraSalida() + ", duración " + p.getDuracion().toMinutes()
                    + " min, " + (p.esInternacional() ? "internacional" : "nacional"));
            for (EscalaTecnica e : p.getEscalas()) {
                System.out.println("     " + e);
            }
        }
    }

    private void listarPasajeros() {
        System.out.println("--- Pasajeros ---");
        List<Pasajero> lista = sistema.listarPasajeros();
        if (lista.isEmpty()) {
            System.out.println("(sin registros)");
        }
        for (Pasajero p : lista) {
            System.out.println(" - " + p);
            for (Reserva r : p.obtenerHistorialReservas()) {
                System.out.println("     " + r);
            }
        }
    }

    private void imprimir(String titulo, Collection<?> items) {
        System.out.println("--- " + titulo + " ---");
        if (items.isEmpty()) {
            System.out.println("(sin registros)");
        } else {
            items.forEach(i -> System.out.println(" - " + i));
        }
    }

    // ---------- Lectura de datos ----------

    private String leerTexto(String prompt) {
        System.out.print(prompt + ": ");
        return in.nextLine().trim();
    }

    private int leerEntero(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(leerTexto(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número entero.");
            }
        }
    }

    private LocalDate leerFecha(String prompt) {
        while (true) {
            try {
                return LocalDate.parse(leerTexto(prompt));
            } catch (DateTimeParseException e) {
                System.out.println("Formato inválido. Use AAAA-MM-DD.");
            }
        }
    }

    private LocalTime leerHora(String prompt) {
        while (true) {
            try {
                return LocalTime.parse(leerTexto(prompt));
            } catch (DateTimeParseException e) {
                System.out.println("Formato inválido. Use HH:mm (ej. 08:30).");
            }
        }
    }

    private Set<DayOfWeek> leerDias() {
        while (true) {
            try {
                String[] partes = leerTexto("Días de operación (1=Lun ... 7=Dom, separados por coma)").split(",");
                Set<DayOfWeek> dias = EnumSet.noneOf(DayOfWeek.class);
                for (String parte : partes) {
                    dias.add(DayOfWeek.of(Integer.parseInt(parte.trim())));
                }
                return dias;
            } catch (NumberFormatException | DateTimeException e) {
                System.out.println("Entrada inválida. Ejemplo: 1,4");
            }
        }
    }
}
