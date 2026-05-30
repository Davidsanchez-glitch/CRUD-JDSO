
package main;


import main.GUI.FrmLogin; // Importamos tu ventana de login

public class Main {

    public static void main(String[] args) {
        // Creamos la ventana de login
        FrmLogin login = new FrmLogin();
        
        // La centramos en la pantalla
        login.setLocationRelativeTo(null);
        
        // La hacemos visible
        login.setVisible(true);
    }
}
