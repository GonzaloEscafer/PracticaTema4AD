

import java.util.List;


public class Casa {
    private String nombreCasa;
    private List<Habitacion> habitaciones; // Relación 1-N
    private Persona propietario;

    public Casa() {}

    public Casa(String nombreCasa, List<Habitacion> habitaciones, Persona propietario) {
        this.nombreCasa = nombreCasa;
        this.habitaciones = habitaciones;
        this.propietario = propietario;
    }

    // Getters y Setters
    public String getNombreCasa() { return nombreCasa; }
    public void setNombreCasa(String nombreCasa) { this.nombreCasa = nombreCasa; }

    public List<Habitacion> getHabitaciones() { return habitaciones; }
    public void setHabitaciones(List<Habitacion> habitaciones) { this.habitaciones = habitaciones; }

    public Persona getPropietario() { return propietario; }
    public void setPropietario(Persona propietario) { this.propietario = propietario; }

    @Override
    public String toString() {
        return "CASA: " + nombreCasa + "\n" +
               "PROPIETARIO: " + propietario + "\n" +
               "HABITACIONES: " + habitaciones;
    }
}