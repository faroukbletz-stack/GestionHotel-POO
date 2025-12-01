
package modelo;

public class Factura {
    
    // Atributos
    private int numeroFactura;
    private Estadia estadia;
    private double totalNoches;
    private double totalServicios;
    private double totalGeneral;
    
    // Constructor vacio
    public Factura() {
    }
    
    // Constructor principal
    public Factura(int numeroFactura, Estadia estadia) {
        this.numeroFactura = numeroFactura;
        this.estadia = estadia;
        
        // total por noches
        this.totalNoches = estadia.getHabitacionAsignada().getPrecioPorNoche()*estadia.calcularNoches();

        // total por servicios (por ahora sin cálculos avanzados)
        this.totalServicios = estadia.calcularTotalServicios();

        // total general (suma simple)
        this.totalGeneral = totalNoches + totalServicios;
    }
    
    // Getters y setters
    public int getNumeroFactura() {
        return numeroFactura;
    }

    public void setNumeroFactura(int numeroFactura) {
        this.numeroFactura = numeroFactura;
    }

    public Estadia getEstadia() {
        return estadia;
    }

    public void setEstadia(Estadia estadia) {
        this.estadia = estadia;
    }

    public double getTotalNoches() {
        return totalNoches;
    }

    public void setTotalNoches(double totalNoches) {
        this.totalNoches = totalNoches;
    }

    public double getTotalServicios() {
        return totalServicios;
    }

    public void setTotalServicios(double totalServicios) {
        this.totalServicios = estadia.calcularTotalServicios();
    }

    public double getTotalGeneral() {
        return totalGeneral;
    }

    public void setTotalGeneral(double totalGeneral) {
        this.totalGeneral = totalNoches + totalServicios;
    }
    
    @Override
    public String toString() {
        return "Factura Nº " + numeroFactura
                + " | Huésped: " + estadia.getReservacion().getHuesped().getNombre()
                + " " + estadia.getReservacion().getHuesped().getApellido()
                + " | Habitación: " + estadia.getHabitacionAsignada().getNumero()
                + " | Total: S/ " + totalGeneral;
    }
}
