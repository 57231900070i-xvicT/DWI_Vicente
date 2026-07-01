
package dao;
import modelo.Rol;
import conexion.ConexionMySQL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DAORol 
{
   public ArrayList<Rol> listar()
   
   {
        ArrayList<Rol> lista = new ArrayList<>();
        String sql = "SELECT * FROM roles";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) 
            
            {
                Rol r = new Rol();
                r.setIdRol(rs.getInt("id_rol"));
                r.setNombreRol(rs.getString("nombre_rol"));
                lista.add(r);
            }
        } catch (SQLException e) 
        {
            e.printStackTrace();
        }
        return lista;
    }    
}
