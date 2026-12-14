package tema04.ejemplos_clase;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

public class HospitalClase {
    public static Scanner sc = new Scanner(System.in);

    public static List<Paciente> crearPacientesDePrueba() {
        return new ArrayList<>(List.of(
                new Paciente("P01", "Ana", "Martín Ruiz", LocalDate.of(1999, 3, 12), "000000001"),
                new Paciente("P02", "Marc", "Soler Vidal", LocalDate.of(1987, 7, 24), "000000002"),
                new Paciente("P03", "Nora", "Pérez Gil", LocalDate.of(2002, 1, 8), "000000003"),
                new Paciente("P01", "Ana", "Martín Ruiz", LocalDate.of(1999, 3, 12), "000000009"),
                new Paciente("P04", "Hugo", "Navarro Puig", LocalDate.of(1975, 11, 3), "000000004"),
                new Paciente("P05", "Sara", "Ferrer Costa", LocalDate.of(1992, 5, 16), "000000005"),
                new Paciente("P06", "Pau", "Torres Miró", LocalDate.of(1968, 9, 30), "000000006")
        ));
    }

    public static List<VisitaPaciente> crearVisitasDePrueba() {
        LocalDateTime inicio = LocalDate.now().minusDays(1).atTime(9, 0);

        return new ArrayList<>(List.of(
                new VisitaPaciente("P01", inicio, 1, "Dolor leve de garganta"),
                new VisitaPaciente("P02", inicio.plusMinutes(5), 4, "Dolor de muñeca tras una caída"),
                new VisitaPaciente("P03", inicio.plusMinutes(10), 7, "Dolor abdominal intenso"),
                new VisitaPaciente("P04", inicio.plusMinutes(15), 9, "Dificultad para respirar"),
                new VisitaPaciente("P05", inicio.plusMinutes(20), 8, "Traumatismo en la pierna"),
                new VisitaPaciente("P06", inicio.plusMinutes(25), 10, "Pérdida de consciencia por JAVA"),
                new VisitaPaciente("P02", inicio.plusMinutes(30), 6, "Aumento del dolor de muñeca"),
                new VisitaPaciente("P01", inicio.plusMinutes(35), 3, "Molestias persistentes al tragar")
        ));
    }

    public static Map<String, List<VisitaPaciente>> historialPacientes = new HashMap<>();
    public static Set<Paciente> registro = new HashSet<>();
    public static Queue<VisitaPaciente> graves = new ArrayDeque<>();
    public static Queue<VisitaPaciente> moderados = new ArrayDeque<>();
    public static Queue<VisitaPaciente> leves = new ArrayDeque<>();

    static void main() {
        //1. Creacion de variables
        List<Paciente> pacientesDePrueba = crearPacientesDePrueba();
        List<VisitaPaciente> visitas = crearVisitasDePrueba();

        //2. Bloque 1
        //Mientras hay datos de prueba, añade los datos definitivos al registro unico SET
        while (!pacientesDePrueba.isEmpty()) {
            Paciente pacienteActual = pacientesDePrueba.removeFirst();
            if (registro.add(pacienteActual)) {
                System.out.println("Paciente añadido: " + pacienteActual);
            } else {
                System.out.println("No se pudo registrar el paciente porque esta duplicado");
            }
        }

        // Por cada paciente del registro voy al diccionario y creo una lista NUEVA de visitas que sera el historial
        for (Paciente paciente : registro) {
            String id = paciente.getId();
            historialPacientes.put(id, new ArrayList<>());
        }

        System.out.println("Visitas a procesar: " + visitas);

        // Por cada visita que ha venido al hospital a ser atendido, añado a SU historial una visita PROVISIONAL
        for (VisitaPaciente visitaPaciente : visitas) {
            historialPacientes.get(visitaPaciente.getId()).add(visitaPaciente);
            //String id = visitaPaciente.getId();
            //List<VisitaPaciente> visitasPorId = historialPacientes.get(id);
            //System.out.println("Antes : " + visitasPorId);
            //visitasPorId.add(visitaPaciente);
            //System.out.println("Despues : " + visitasPorId);
            System.out.println("Visita antes de clasificar: " + visitaPaciente);
            clasificarVisita(visitaPaciente);
            System.out.println("Visita despues de clasificar: " + visitaPaciente);
            if (visitaPaciente.getPrioridad() == 10)
                System.out.println(historialPacientes.get(visitaPaciente.getId()));

        }

        System.out.println("Cola graves: " + graves);
        System.out.println("Cola moderados: " + moderados);
        System.out.println("Cola leves: " + leves);
        mostrarMenuInicial(new Scanner(System.in));
    }

    public static void mostrarMenuInicial(Scanner teclado) {
        while (true) {
            System.out.println("""
                    
                    --- Urgencias hospitalarias ---
                    1. Mostrar pacientes registrados
                    2. Consultar el historial de un paciente
                    3. Mostrar salas
                    4. Atender paciente
                    0. Salir
                    """);
            System.out.print("Elige una opción: ");
            if (!teclado.hasNextLine()) {
                return;
            }

            switch (teclado.nextLine().trim()) {
                case "1" -> {
                    for (Paciente paciente : registro) {
                        System.out.println(paciente);
                    }
                    System.out.println("Total de pacientes registrados: " + registro.size());
                    System.out.println("Lista de pacientes registrados: " + registro);
                }
                case "2" -> {
                    System.out.print("Introduce el ID del paciente: ");
                    if (!teclado.hasNextLine()) {
                        return;
                    }
                    String id = teclado.nextLine().trim().toUpperCase();
                    List<VisitaPaciente> historial = getHistorialPacientes(id);
                    if (historial == null) {
                        System.out.println("No hay ningún paciente registrado con el ID " + id + ".");
                    } else {
                        System.out.println(historial);
                    }
                }

                case "3" -> {
                    mostrarSalas();
                }

                case "4" -> {
                    atenderPaciente();
                }

                case "0" -> {
                    return;
                }
                default -> System.out.println("Opción no válida.");
            }
        }
    }

    public static List<VisitaPaciente> getHistorialPacientes(String id) {
        return historialPacientes.get(id);
    }

    public static void clasificarVisita(VisitaPaciente visitaPaciente) {
        int p = visitaPaciente.getPrioridad();
        switch (p) {
            case 1, 2, 3 -> leves.offer(visitaPaciente);
            case 4, 5, 6 -> moderados.offer(visitaPaciente);
            case 7, 8, 9 -> graves.offer(visitaPaciente);
            case 10 -> atenderPaciente(visitaPaciente);
            default -> System.out.println("Rango de prioridad inválido");
        }
    }

    public static void mostrarSalas() {
        System.out.println("Salas graves con " + graves.size() + " pacientes: " + graves);
        System.out.println("Salas moderados con " + moderados.size() + " pacientes: " + moderados);
        System.out.println("Salas leves con " + leves.size() + " pacientes: " + leves);
    }

    public static void atenderPaciente(VisitaPaciente visitaPaciente) {
        visitaPaciente.atender();
        System.out.println("Visita atendida: " + visitaPaciente);
    }

    public static void atenderPaciente() {
        VisitaPaciente actual = null;
        if (!graves.isEmpty()) {
            actual = graves.poll();
        } else if (!moderados.isEmpty()) {
            actual = moderados.poll();
        } else if (!leves.isEmpty()) {
            actual = leves.poll();
        } else {
            System.out.println("Colas vacias");
            return;
        }

        if (actual != null) atenderPaciente(actual);
    }
}
