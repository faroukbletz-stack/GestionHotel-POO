
package modelo;

public class ServicioAdicional {
    
    // Atributos
    private String nombre;
    private double precio;
    
    // Constructor vacio
    public ServicioAdicional() {    
    }
    
    // Constructor principal
    public ServicioAdicional(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    // Getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return nombre + " - S/ " + precio;
    }
}
