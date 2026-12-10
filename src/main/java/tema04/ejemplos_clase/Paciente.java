package tema04.ejemplos_clase;

import java.time.LocalDate;
import java.util.Objects;

public final class Paciente {
    private final String id;
    private final String nombre;
    private final String apellidos;
    private final LocalDate fechaNacimiento;
    private final String telefono;

    public Paciente(String id, String nombre, String apellidos,
                    LocalDate fechaNacimiento, String telefono) {
        this.id = Objects.requireNonNull(id, "El identificador del paciente es obligatorio");
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.fechaNacimiento = fechaNacimiento;
        this.telefono = telefono;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public String getTelefono() {
        return telefono;
    }

    @Override
    public boolean equals(Object objeto) {
        return objeto instanceof Paciente paciente && id.equals(paciente.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return "Paciente " + id + " - " + nombre + " " + apellidos
                + " | Nacimiento: " + fechaNacimiento + " | Teléfono: " + telefono;
    }
}
