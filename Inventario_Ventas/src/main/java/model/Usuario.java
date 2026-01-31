package model;

import java.sql.Timestamp;

/**
 * Clase que representa un Usuario en el sistema
 * Corresponde a la tabla 'usuarios' en la base de datos
 */
public class Usuario {
    private int idUsuario;
    private String username;
    private String password;
    private String nombres;
    private String apellidos;
    private String email;
    private int idRol;
    private String estado;
    private Timestamp ultimoAcceso;
    private int intentosFallidos;
    private Timestamp bloqueadoHasta;
    private Timestamp fechaCreacion;
    private Timestamp fechaActualizacion;
    
    // Relación con Rol
    private Rol rol;  // Para traer los datos del rol
    private String nombreRol;  // Solo el nombre del rol
    
    // Constructor vacío
    public Usuario() {
    }
    
    // Constructor para login
    public Usuario(String username, String password) {
        this.username = username;
        this.password = password;
    }
    
    // Constructor con parámetros principales
    public Usuario(String username, String password, String nombres, String apellidos, String email, int idRol) {
        this.username = username;
        this.password = password;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.email = email;
        this.idRol = idRol;
        this.estado = "activo";
    }
    
    // Getters y Setters
    public int getIdUsuario() {
        return idUsuario;
    }
    
    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getNombres() {
        return nombres;
    }
    
    public void setNombres(String nombres) {
        this.nombres = nombres;
    }
    
    public String getApellidos() {
        return apellidos;
    }
    
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public int getIdRol() {
        return idRol;
    }
    
    public void setIdRol(int idRol) {
        this.idRol = idRol;
    }
    
    public String getEstado() {
        return estado;
    }
    
    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    public Timestamp getUltimoAcceso() {
        return ultimoAcceso;
    }
    
    public void setUltimoAcceso(Timestamp ultimoAcceso) {
        this.ultimoAcceso = ultimoAcceso;
    }
    
    public int getIntentosFallidos() {
        return intentosFallidos;
    }
    
    public void setIntentosFallidos(int intentosFallidos) {
        this.intentosFallidos = intentosFallidos;
    }
    
    public Timestamp getBloqueadoHasta() {
        return bloqueadoHasta;
    }
    
    public void setBloqueadoHasta(Timestamp bloqueadoHasta) {
        this.bloqueadoHasta = bloqueadoHasta;
    }
    
    public Timestamp getFechaCreacion() {
        return fechaCreacion;
    }
    
    public void setFechaCreacion(Timestamp fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
    
    public Timestamp getFechaActualizacion() {
        return fechaActualizacion;
    }
    
    public void setFechaActualizacion(Timestamp fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }
    
    public Rol getRol() {
        return rol;
    }
    
    public void setRol(Rol rol) {
        this.rol = rol;
    }
    
    public String getNombreRol() {
        return nombreRol;
    }
    
    public void setNombreRol(String nombreRol) {
        this.nombreRol = nombreRol;
    }
    
    // Métodos de utilidad
    public String getNombreCompleto() {
        return nombres + " " + apellidos;
    }
    
    public boolean estaActivo() {
        return "activo".equals(estado);
    }
    
    public boolean estaBloqueado() {
        if (bloqueadoHasta == null) {
            return false;
        }
        return bloqueadoHasta.after(new Timestamp(System.currentTimeMillis()));
    }
    
    // Método toString
    @Override
    public String toString() {
        return "Usuario{" +
                "idUsuario=" + idUsuario +
                ", username='" + username + '\'' +
                ", nombres='" + nombres + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", email='" + email + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
}