
package modelo;

public class Empleado {
    
    // Atributos
    private String dni;
    private String nombre;
    private String apellido;
    private String usuario;
    private String contraseña;
    private String rol;
    
    // Constructor vacio
    public Empleado(){
           
    }
    
    // Constructor principal
    public Empleado(String dni, String nombre, String apellido, String usuario, String contraseña, String rol) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.usuario = usuario;
        this.contraseña = contraseña;
        this.rol = rol;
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

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
    
    @Override
    public String toString() {
        return nombre + " " + apellido + " (" + rol + ")";
    }    
}
