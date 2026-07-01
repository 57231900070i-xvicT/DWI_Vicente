
package modelo;

public class Usuario 
{
  private int idUsuario;
    private String nombres;
    private String apellido1;
    private String apellido2;
    private String correo;
    private String contrasena;
    private String estado;            
    private int idRol;
    private String nombreRol;         
    private String tokenVerificacion;
    private boolean verificado;

    public Usuario() 
    {
        idUsuario = 0;
        nombres = "";
        apellido1 = "";
        apellido2 = "";
        correo = "";
        contrasena = "";
        estado = "inactivo";
        idRol = 1;
        nombreRol = "";
        tokenVerificacion = "";
        verificado = false;
    }

    public String getNombreCompleto() 
    {
        return nombres + " " + apellido1 + " " + apellido2;
    }

    public int getIdUsuario() 
    {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) 
    {
        this.idUsuario = idUsuario;
    }

    public String getNombres() 
    {
        return nombres;
    }

    public void setNombres(String nombres) 
    {
        this.nombres = nombres;
    }

    public String getApellido1() 
    {
        return apellido1;
    }

    public void setApellido1(String apellido1) 
    {
        this.apellido1 = apellido1;
    }

    public String getApellido2() 
    {
        return apellido2;
    }

    public void setApellido2(String apellido2) 
    {
        this.apellido2 = apellido2;
    }

    public String getCorreo() 
    {
        return correo;
    }

    public void setCorreo(String correo) 
    {
        this.correo = correo;
    }

    public String getContrasena() 
    {
        return contrasena;
    }

    public void setContrasena(String contrasena) 
    {
        this.contrasena = contrasena;
    }

    public String getEstado() 
    {
        return estado;
    }

    public void setEstado(String estado) 
    {
        this.estado = estado;
    }

    public int getIdRol() 
    {
        return idRol;
    }

    public void setIdRol(int idRol) 
    {
        this.idRol = idRol;
    }

    public String getNombreRol() 
    {
        return nombreRol;
    }

    public void setNombreRol(String nombreRol) 
    {
        this.nombreRol = nombreRol;
    }

    public String getTokenVerificacion() 
    {
        return tokenVerificacion;
    }

    public void setTokenVerificacion(String tokenVerificacion) 
    {
        this.tokenVerificacion = tokenVerificacion;
    }

    public boolean isVerificado() 
    {
        return verificado;
    }

    public void setVerificado(boolean verificado) 
    {
        this.verificado = verificado;
    }   
}
