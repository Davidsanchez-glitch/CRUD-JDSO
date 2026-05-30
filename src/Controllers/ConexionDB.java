package Controllers;
import java.sql.*;

public class ConexionDB {
    public Connection conn;
    String url = "jdbc:mysql://localhost:3306/tienda"; // Revisa si mi puerto es 3306 o 3307
    String user = "root";
    String pass = "admin";

    public Connection Conexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
        return conn;
    }
}