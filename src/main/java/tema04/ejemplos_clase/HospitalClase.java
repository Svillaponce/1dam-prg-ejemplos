package tema04.ejemplos_clase;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

public class HospitalClase {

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

    static void main() {
        //1. Creacion de variables
        List<Paciente> pacientesDePrueba = crearPacientesDePrueba();
        List<VisitaPaciente> visitas = crearVisitasDePrueba();
        Map<String, List<VisitaPaciente>> historialPacientes = new HashMap<>();
        Set<Paciente> registro = new HashSet<>();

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

        // Por cada visita que ha venido al hospital a ser atendido, añado a SU historial una visita PROVISIONAL
        for (VisitaPaciente visitaPaciente : visitas) {
            //String id = visitaPaciente.getId();
            historialPacientes.get(visitaPaciente.getId()).add(visitaPaciente);
            //List<VisitaPaciente> visitasPorId = historialPacientes.get(id);
            //System.out.println("Antes : " + visitasPorId);
            //visitasPorId.add(visitaPaciente);
            //System.out.println("Despues : " + visitasPorId);
        }

    }
}
