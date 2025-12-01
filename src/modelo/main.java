
package modelo;
import vista.FrmLogin;

public class main {

    public static void main(String[] args) {
        SistemaHotel sistema = new SistemaHotel(); //Creación del sistema
        FrmLogin login = new FrmLogin(sistema); //Creación Login
        login.setVisible(true); //Ejecutar ventana login
    }
    
}
