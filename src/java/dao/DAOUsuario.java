package dao;

import modelo.Usuario;
import conexion.ConexionMySQL;
import util.PasswordUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DAOUsuario 
{

    public boolean correoExiste(String correo) 
    {
        String sql = "SELECT id_usuario FROM usuarios WHERE correo = ?";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) 
        {
            ps.setString(1, correo);
            try (ResultSet rs = ps.executeQuery()) 
            {
                return rs.next();
            }
        } catch (SQLException e) 
        {
            e.printStackTrace();
            return false;
        }
    }

    public boolean registrar(Usuario u) 
    
    {
        String sql = "INSERT INTO usuarios "
                + "(nombres, apellido1, apellido2, correo, contrasena, estado, id_rol, token_verificacion, verificado) "
                + "VALUES (?, ?, ?, ?, ?, 'inactivo', ?, ?, false)";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getNombres());
            ps.setString(2, u.getApellido1());
            ps.setString(3, u.getApellido2());
            ps.setString(4, u.getCorreo());
            ps.setString(5, u.getContrasena());
            ps.setInt(6, u.getIdRol());
            ps.setString(7, u.getTokenVerificacion());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) 
        {
            e.printStackTrace();
            return false;
        }
    }

    public Usuario buscarPorCorreo(String correo) 
    
    {
        String sql = "SELECT u.*, r.nombre_rol FROM usuarios u "
                + "JOIN roles r ON u.id_rol = r.id_rol WHERE u.correo = ?";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) 
        {
            ps.setString(1, correo);
            try (ResultSet rs = ps.executeQuery()) 
            {
                if (rs.next()) 
                {
                    return mapear(rs);
                }
            }
        } catch (SQLException e) 
        {
            e.printStackTrace();
        }
        return null;
    }

    public Usuario buscarPorId(int idUsuario) 
    {
        String sql = "SELECT u.*, r.nombre_rol FROM usuarios u "
                + "JOIN roles r ON u.id_rol = r.id_rol WHERE u.id_usuario = ?";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) 
        {
            ps.setInt(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) 
            {
                if (rs.next()) 
                {
                    return mapear(rs);
                }
            }
        } catch (SQLException e) 
        {
            e.printStackTrace();
        }
        return null;
    }

    public ArrayList<Usuario> listar() 
    {
        ArrayList<Usuario> lista = new ArrayList<>();
        String sql = "SELECT u.*, r.nombre_rol FROM usuarios u "
                + "JOIN roles r ON u.id_rol = r.id_rol ORDER BY u.id_usuario DESC";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) 
        {
            while (rs.next()) 
            {
                lista.add(mapear(rs));
            }
        } catch (SQLException e) 
            {
                e.printStackTrace();
            }
        return lista;
    }

    /**
     * Verifica la cuenta comparando correo + código de verificación.
     * Se exige el correo además del código porque el código de 6 dígitos
     * no es único a nivel global (a diferencia de un UUID).
     */
    public boolean verificarCuenta(String correo, String codigo) {
        String sql = "UPDATE usuarios SET verificado = true, token_verificacion = NULL "
                   + "WHERE correo = ? AND token_verificacion = ? AND verificado = false";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, correo);
            ps.setString(2, codigo);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Genera un nuevo código de verificación y lo guarda para el correo indicado.
     * Útil para el botón "reenviar código". Devuelve el código generado, o null si falla.
     */
    public String regenerarCodigoVerificacion(String correo) {
        String nuevoCodigo = PasswordUtil.generarCodigoVerificacion();
        String sql = "UPDATE usuarios SET token_verificacion = ? "
                   + "WHERE correo = ? AND verificado = false";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nuevoCodigo);
            ps.setString(2, correo);
            int filas = ps.executeUpdate();
            return filas > 0 ? nuevoCodigo : null;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean cambiarEstado(int idUsuario, String estado) {
        String sql = "UPDATE usuarios SET estado = ? WHERE id_usuario = ?";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, estado);
            ps.setInt(2, idUsuario);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean actualizar(Usuario u) {
        String sql = "UPDATE usuarios SET nombres = ?, apellido1 = ?, apellido2 = ?, "
                + "id_rol = ?, estado = ? WHERE id_usuario = ?";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getNombres());
            ps.setString(2, u.getApellido1());
            ps.setString(3, u.getApellido2());
            ps.setInt(4, u.getIdRol());
            ps.setString(5, u.getEstado());
            ps.setInt(6, u.getIdUsuario());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminar(int idUsuario) {
        String sql = "DELETE FROM usuarios WHERE id_usuario = ?";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Verifica correo + contraseña. NO valida aquí si está verificado/activo;
     * eso lo decide el Servlet_Login para poder mostrar el mensaje correcto
     * (correo no verificado / cuenta pendiente / cuenta rechazada).
     */
    public Usuario autenticar(String correo, String passwordPlano) {
        Usuario u = buscarPorCorreo(correo);
        if (u == null) {
            return null;
        }
        if (!PasswordUtil.verificar(passwordPlano, u.getContrasena())) {
            return null;
        }
        return u;
    }

    private Usuario mapear(ResultSet rs) throws SQLException {
        Usuario u = new Usuario();
        u.setIdUsuario(rs.getInt("id_usuario"));
        u.setNombres(rs.getString("nombres"));
        u.setApellido1(rs.getString("apellido1"));
        u.setApellido2(rs.getString("apellido2"));
        u.setCorreo(rs.getString("correo"));
        u.setContrasena(rs.getString("contrasena"));
        u.setEstado(rs.getString("estado"));
        u.setIdRol(rs.getInt("id_rol"));
        u.setNombreRol(rs.getString("nombre_rol"));
        u.setTokenVerificacion(rs.getString("token_verificacion"));
        u.setVerificado(rs.getBoolean("verificado"));
        return u;
    }
}