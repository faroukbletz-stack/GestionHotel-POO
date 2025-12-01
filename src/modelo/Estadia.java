
package modelo;
import java.time.LocalDate;
import java.util.ArrayList;
import java.time.temporal.ChronoUnit;

public class Estadia {
    
    // Atributos
    private Reservacion reservacion;
    private Habitacion habitacionAsignada;
    private LocalDate fechaCheckIn;
    private LocalDate fechaCheckOut;
    private ArrayList<ServicioAdicional> consumos;
       
    // Constructor vacio
    public Estadia() {    
    }
    
    // Constructor principal
    public Estadia(Reservacion reservacion, Habitacion habitacionAsignada, LocalDate fechaCheckIn) {
        this.reservacion = reservacion;
        this.habitacionAsignada = habitacionAsignada;
        this.fechaCheckIn = fechaCheckIn;
        this.consumos = new ArrayList<>();
    }

    // Getters y Setters
    public Reservacion getReservacion() {
        return reservacion;
    }

    public void setReservacion(Reservacion reservacion) {
        this.reservacion = reservacion;
    }

    public Habitacion getHabitacionAsignada() {
        return habitacionAsignada;
    }

    public void setHabitacionAsignada(Habitacion habitacionAsignada) {
        this.habitacionAsignada = habitacionAsignada;
    }

    public LocalDate getFechaCheckIn() {
        return fechaCheckIn;
    }

    public void setFechaCheckIn(LocalDate fechaCheckIn) {
        this.fechaCheckIn = fechaCheckIn;
    }

    public LocalDate getFechaCheckOut() {
        return fechaCheckOut;
    }

    public void setFechaCheckOut(LocalDate fechaCheckOut) {
        this.fechaCheckOut = fechaCheckOut;
    }

    public ArrayList<ServicioAdicional> getConsumos() {
        return consumos;
    }

    public void setConsumos(ArrayList<ServicioAdicional> consumos) {
        this.consumos = consumos;
    }
    
    // Metodo para agregar consumos
    public void agregarConsumo(ServicioAdicional s) {
        consumos.add(s);
    }
    
    // Metodo para calcular costo de servicios
    public double calcularTotalServicios() {
        double total = 0;
        for (ServicioAdicional s : consumos) {
            total += s.getPrecio();
        }
        return total;
    }
    
    // Metodo para calcular noches
    public long calcularNoches() {
        long dias = ChronoUnit.DAYS.between(fechaCheckIn, fechaCheckOut);
        if (dias <= 0) dias = 1;
        return dias;
    }
    
    @Override
    public String toString() {
        String texto = "Estadía de " 
                + reservacion.getHuesped().getNombre() + " " 
                + reservacion.getHuesped().getApellido()
                + " | Habitación: " + habitacionAsignada.getNumero()
                + " | Check-in: " + fechaCheckIn;

        if (fechaCheckOut != null) {
            texto += " | Check-out: " + fechaCheckOut
                   + " | Noches: " + calcularNoches();
        }

        return texto;
    }
}
