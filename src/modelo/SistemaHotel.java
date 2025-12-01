
package modelo;
import java.util.ArrayList;
import java.time.LocalDate;

public class SistemaHotel {
    
    // Atributos
    private ArrayList<Empleado> empleados;
    private ArrayList<Habitacion> habitaciones;
    private ArrayList<Huesped> huespedes;
    private ArrayList<Reservacion> reservaciones;
    private ArrayList<Estadia> estadias;
    private ArrayList<Factura> facturas;
    
    // Constructor 
    public SistemaHotel() {
        empleados = new ArrayList<>();
        habitaciones = new ArrayList<>();
        huespedes = new ArrayList<>();
        reservaciones = new ArrayList<>();
        estadias = new ArrayList<>();
        facturas = new ArrayList<>();
        
        // Empleados por default
        empleados.add(new Administrador("10000001", "Carlos", "Ramos", "admin", "1234"));
        empleados.add(new Recepcionista("20000002", "María", "Lopez", "recep", "1234"));
    }
    
    // Registro empleado
    public void registrarEmpleado(Empleado e) {
        empleados.add(e);
    }
    
    // Registo habitacion
    public void registrarHabitacion(Habitacion h) {
        habitaciones.add(h);
    }
    
    // Registro huesped
    public void registrarHuesped(Huesped h) {
        huespedes.add(h);
    }
    
    // Registro reservacion
    public void registrarReservacion(Reservacion r) {
        reservaciones.add(r);
    }

    // Busqueda de habitacion por tipo
    public Habitacion buscarHabitacionDisponible(String tipo) {
        for (Habitacion h : habitaciones) {
            if (h.getTipo().equals(tipo) && h.getEstado().equals("Disponible")) {
                return h;
            }
        }
        return null;
    }
    
    public Huesped buscarHuesped(String dni) {
        for (Huesped h : huespedes) {
            if (h.getDni().equals(dni)) {
                return h;
            }
        }
        return null;
    }
    
    // Crear estadia
    public Estadia hacerCheckIn(Reservacion r, Habitacion h, LocalDate fecha) {
        h.setEstado("Ocupada");
        Estadia e = new Estadia(r, h, fecha);
        estadias.add(e);
        return e;
    }
    
    // Liberar habitacion
    public void hacerCheckOut(Estadia e, LocalDate fechaSalida) {
        e.setFechaCheckOut(fechaSalida);
        e.getHabitacionAsignada().setEstado("Disponible");
    }
    
    // Crear factura
    public Factura generarFactura(int numero, Estadia e) {
        Factura f = new Factura(numero, e);
        facturas.add(f);
        return f;
    }
    
    public ArrayList<Huesped> getListaHuespedes() {
        return huespedes;
    }
    
    public ArrayList<Reservacion> getListaReservaciones() { 
        return reservaciones; 
    }
    
    public ArrayList<Estadia> getListaEstadias() {
        return estadias;
    }
    
    public Empleado validarLogin(String usuario, String contraseña) {
        for (Empleado e : empleados) {
            if (e.getUsuario().equals(usuario) &&
                e.getContraseña().equals(contraseña)) {
                return e;
            }
        }
        return null;
    }
    
    // Buscar por DNI
    public Empleado buscarEmpleadoPorDni(String dni) {
        for (Empleado e : empleados) {
            if (e.getDni().equals(dni)) {
                return e;
            }
        }
        return null;
    }

    // Buscar por usuario (para login)
    public Empleado buscarEmpleadoPorUsuario(String usuario) {
        for (Empleado e : empleados) {
            if (e.getUsuario().equals(usuario)) {
                return e;
            }
        }
        return null;
    }

    // Modificar datos de un empleado existente
    public boolean modificarEmpleado(Empleado actualizado) {
        for (int i = 0; i < empleados.size(); i++) {
            if (empleados.get(i).getDni().equals(actualizado.getDni())) {
                empleados.set(i, actualizado);
                return true;
            }
        }
        return false;
    }

    // Eliminar empleado
    public boolean eliminarEmpleado(String dni) {
        for (Empleado e : empleados) {
            if (e.getDni().equals(dni)) {
                empleados.remove(e);
                return true;
            }
        }
        return false;
    }
    
    public ArrayList<Empleado> getListaEmpleados() {
        return empleados;
    }
    
    public Habitacion buscarHabitacion(int numero) {
    for (Habitacion h : habitaciones) {
        if (h.getNumero() == numero) {
            return h;
        }
    }
    return null;
}

    // Modificar habitación
    public boolean modificarHabitacion(Habitacion actualizada) {
        for (int i = 0; i < habitaciones.size(); i++) {
            if (habitaciones.get(i).getNumero() == actualizada.getNumero()) {
                habitaciones.set(i, actualizada);
                return true;
            }
        }
        return false;
    }

    // Eliminar habitación
    public boolean eliminarHabitacion(int numero) {
        for (Habitacion h : habitaciones) {
            if (h.getNumero() == numero) {
                habitaciones.remove(h);
                return true;
            }
        }
        return false;
    }

    // Para obtener la lista (útil para tablas)
    public ArrayList<Habitacion> getListaHabitaciones() {
        return habitaciones;
}
}
