
package modelo;

public class Recepcionista extends Empleado {
    
    public Recepcionista(String dni, String nombre, String apellido, String usuario, String contraseña) {
        super(dni, nombre, apellido, usuario, contraseña, "RECEPCIONISTA");
    }
}
