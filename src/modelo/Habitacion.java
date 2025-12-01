
package modelo;

public class Habitacion {
    
    // Atributos
    private int numero;
    private int piso;
    private double precioPorNoche;
    private String tipo;
    private String estado;

    // Constructor vacio
    public Habitacion() {    
    }
    
    // Constructor principal
    public Habitacion(int numero, int piso, double precioPorNoche, String tipo) {
        this.numero = numero;
        this.piso = piso;
        this.precioPorNoche = precioPorNoche;
        this.tipo = tipo;
        this.estado = "Disponible"; 
    }
 
    // Getters y setters
    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getPiso() {
        return piso;
    }

    public void setPiso(int piso) {
        this.piso = piso;
    }

    public double getPrecioPorNoche() {
        return precioPorNoche;
    }

    public void setPrecioPorNoche(double precioPorNoche) {
        this.precioPorNoche = precioPorNoche;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Habitación " + numero + " (" + tipo + ") - " + estado;
    }
}
