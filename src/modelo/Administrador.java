
package modelo;

public class Administrador extends Empleado {

    public Administrador(String dni, String nombre, String apellido, String usuario, String contraseña) {
        super(dni, nombre, apellido, usuario, contraseña, "ADMIN");
    }
    
}
