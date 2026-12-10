package tema04.ejemplos_clase;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class VisitaPaciente {
    private final String idVisita;
    private final String id;
    private final LocalDateTime fechaEntrada;
    private LocalDateTime fechaSalida;
    private final int prioridad;
    private final String motivo;
    private String diagnostico;
    private String tratamiento;
    private String medicoResponsable;
    private boolean atendido;

    public VisitaPaciente(String id, int prioridad, String motivo) {
        this(id, LocalDateTime.now(), prioridad, motivo);
    }

    public VisitaPaciente(String id, LocalDateTime fechaEntrada, int prioridad, String motivo) {
        if (prioridad < 1 || prioridad > 10) {
            throw new IllegalArgumentException("La prioridad debe estar entre 1 y 10");
        }
        this.idVisita = UUID.randomUUID().toString();
        this.id = Objects.requireNonNull(id, "El identificador del paciente es obligatorio");
        this.fechaEntrada = Objects.requireNonNull(fechaEntrada, "La fecha de entrada es obligatoria");
        this.prioridad = prioridad;
        this.motivo = motivo;
    }

    public String getIdVisita() {
        return idVisita;
    }

    public String getId() {
        return id;
    }

    public LocalDateTime getFechaEntrada() {
        return fechaEntrada;
    }

    public LocalDateTime getFechaSalida() {
        return fechaSalida;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public String getMotivo() {
        return motivo;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public String getTratamiento() {
        return tratamiento;
    }

    public String getMedicoResponsable() {
        return medicoResponsable;
    }

    public boolean isAtendido() {
        return atendido;
    }

    public void atender() {
        if (atendido) {
            return;
        }

        // Los datos médicos son ficticios y sirven para practicar con las colecciones.
        diagnostico = "Diagnóstico simulado";
        tratamiento = "Tratamiento simulado";
        medicoResponsable = "Profesional de guardia (simulado)";
        fechaSalida = LocalDateTime.now();
        atendido = true;
    }

    @Override
    public String toString() {
        String resumen = "Visita " + idVisita + " | Paciente: " + id + " | Entrada: " + fechaEntrada
                + " | Prioridad: " + prioridad + " | Motivo: " + motivo;
        if (!atendido) {
            return resumen + " | Pendiente";
        }
        return resumen + " | Atendida | Salida: " + fechaSalida + " | Diagnóstico: " + diagnostico
                + " | Tratamiento: " + tratamiento + " | Responsable: " + medicoResponsable;
    }
}
