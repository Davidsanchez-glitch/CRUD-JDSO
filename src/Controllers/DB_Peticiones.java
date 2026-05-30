package Controllers;
import DAO.RequestDAO;
import java.sql.*;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class DB_Peticiones implements RequestDAO {
    ConexionDB con = new ConexionDB();
    Connection connection = con.Conexion();

    @Override
    public void NewProducto(String nombre, String descripcion, int cantidad) {
        try {
            PreparedStatement ps = connection.prepareStatement("INSERT INTO productos (Nombre_Producto, Descripcion_Producto, Cantidad) VALUES (?, ?, ?)");
            ps.setString(1, nombre);
            ps.setString(2, descripcion);
            ps.setInt(3, cantidad);
            ps.executeUpdate();
        } catch (SQLException e) { System.out.println(e); }
    }

    @Override
    public void ShowProducto(JTable table) {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID"); model.addColumn("Nombre"); model.addColumn("Descripción"); model.addColumn("Cantidad");
        try {
            Statement st = connection.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM productos");
            while (rs.next()) {
                model.addRow(new Object[]{rs.getInt(1), rs.getString(2), rs.getString(3), rs.getInt(4)});
            }
            table.setModel(model);
        } catch (SQLException e) { System.out.println(e); }
    }

    @Override
    public void UpdateProducto(String nombre, String descripcion, int cantidad, int id) {
        try {
            PreparedStatement ps = connection.prepareStatement("UPDATE productos SET Nombre_Producto=?, Descripcion_Producto=?, Cantidad=? WHERE ID_Producto=?");
            ps.setString(1, nombre);
            ps.setString(2, descripcion);
            ps.setInt(3, cantidad);
            ps.setInt(4, id);
            ps.executeUpdate();
        } catch (SQLException e) { System.out.println(e); }
    }

    @Override
    public void DeleteProducto(int id) {
        try {
            PreparedStatement ps = connection.prepareStatement("DELETE FROM productos WHERE ID_Producto=?");
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { System.out.println(e); }
    }
    
    
    public boolean validarLogin(String user, String pass) {
    try {
        // Esta consulta busca si el usuario y clave existen en la tabla del PDF
        String sql = "SELECT * FROM usuarios WHERE Nombre=? AND Contrasena=?";
        java.sql.PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, user);
        ps.setString(2, pass);
        java.sql.ResultSet rs = ps.executeQuery();
        
        return rs.next(); // Si encuentra una fila, devuelve true (login exitoso)
    } catch (Exception e) {
        System.out.println("Error en login: " + e.getMessage());
        return false;
    }
}
}