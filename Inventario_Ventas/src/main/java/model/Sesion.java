package model;

import java.sql.Timestamp;

/**
 * Clase que representa una Sesión de usuario
 * Corresponde a la tabla 'sesiones' en la base de datos
 */
public class Sesion {
    private int idSesion;
    private int idUsuario;
    private String token;
    private String ipAddress;
    private String userAgent;
    private Timestamp fechaInicio;
    private Timestamp fechaExpiracion;
    private boolean activa;
    
    // Relación con Usuario
    private Usuario usuario;
    
    // Constructor vacío
    public Sesion() {
    }
    
    // Constructor con parámetros principales
    public Sesion(int idUsuario, String token, String ipAddress, String userAgent, Timestamp fechaExpiracion) {
        this.idUsuario = idUsuario;
        this.token = token;
        this.ipAddress = ipAddress;
        this.userAgent = userAgent;
        this.fechaExpiracion = fechaExpiracion;
        this.activa = true;
    }
    
    // Getters y Setters
    public int getIdSesion() {
        return idSesion;
    }
    
    public void setIdSesion(int idSesion) {
        this.idSesion = idSesion;
    }
    
    public int getIdUsuario() {
        return idUsuario;
    }
    
    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }
    
    public String getToken() {
        return token;
    }
    
    public void setToken(String token) {
        this.token = token;
    }
    
    public String getIpAddress() {
        return ipAddress;
    }
    
    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }
    
    public String getUserAgent() {
        return userAgent;
    }
    
    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }
    
    public Timestamp getFechaInicio() {
        return fechaInicio;
    }
    
    public void setFechaInicio(Timestamp fechaInicio) {
        this.fechaInicio = fechaInicio;
    }
    
    public Timestamp getFechaExpiracion() {
        return fechaExpiracion;
    }
    
    public void setFechaExpiracion(Timestamp fechaExpiracion) {
        this.fechaExpiracion = fechaExpiracion;
    }
    
    public boolean isActiva() {
        return activa;
    }
    
    public void setActiva(boolean activa) {
        this.activa = activa;
    }
    
    public Usuario getUsuario() {
        return usuario;
    }
    
    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
    
    // Métodos de utilidad
    public boolean haExpirado() {
        if (fechaExpiracion == null) {
            return true;
        }
        return fechaExpiracion.before(new Timestamp(System.currentTimeMillis()));
    }
    
    public boolean esValida() {
        return activa && !haExpirado();
    }
    
    @Override
    public String toString() {
        return "Sesion{" +
                "idSesion=" + idSesion +
                ", idUsuario=" + idUsuario +
                ", token='" + token + '\'' +
                ", activa=" + activa +
                ", fechaExpiracion=" + fechaExpiracion +
                '}';
    }
}