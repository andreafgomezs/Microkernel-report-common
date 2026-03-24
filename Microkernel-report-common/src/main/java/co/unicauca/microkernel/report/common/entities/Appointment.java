package co.unicauca.microkernel.report.common.entities;

public class Appointment {

    private String paciente;
    private String doctor;
    private String fecha;

    public Appointment(String paciente, String doctor, String fecha) {
        this.paciente = paciente;
        this.doctor = doctor;
        this.fecha = fecha;
    }

    // GETTERS
    public String getPaciente() {
        return paciente;
    }

    public String getDoctor() {
        return doctor;
    }

    public String getFecha() {
        return fecha;
    }

    // SETTERS
    public void setPaciente(String paciente) {
        this.paciente = paciente;
    }

    public void setDoctor(String doctor) {
        this.doctor = doctor;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
}