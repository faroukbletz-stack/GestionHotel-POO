
package modelo;

public class Huesped {
    
    // Atributos
    private String dni;
    private String nombre;
    private String apellido;
    private String contacto;

    // Constructor vacio
    public Huesped() {    
    }

    // Constructor principal
    public Huesped(String dni, String nombre, String apellido, String contacto) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.contacto = contacto;
    }
    
    // Getters y setters
    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }
    
    @Override
    public String toString() {
        return nombre + " " + apellido + " (DNI: " + dni + ")";
    }   
}
