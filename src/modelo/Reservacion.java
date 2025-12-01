
package modelo;
import java.time.LocalDate;

public class Reservacion {
    
    // Atributos
    private Huesped huesped;
    private String tipoHabitacion; 
    private LocalDate fechaInicio;
    private LocalDate fechaFin;

    // Constructor vacio
    public Reservacion() {  
    }

    // Constructor principal
    public Reservacion(Huesped huesped, String tipoHabitacion, LocalDate fechaInicio, LocalDate fechaFin) {
        this.huesped = huesped;
        this.tipoHabitacion = tipoHabitacion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    // Getters y setters
    public Huesped getHuesped() {
        return huesped;
    }

    public void setHuesped(Huesped huesped) {
        this.huesped = huesped;
    }

    public String getTipoHabitacion() {
        return tipoHabitacion;
    }

    public void setTipoHabitacion(String tipoHabitacion) {
        this.tipoHabitacion = tipoHabitacion;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }
    
    @Override
    public String toString() {
        return "Reservación de " + huesped.getNombre() + " " + huesped.getApellido() +
                " (" + tipoHabitacion + ") " +
                " del " + fechaInicio.toString() +
                " al " + fechaFin.toString();
    }    
}
