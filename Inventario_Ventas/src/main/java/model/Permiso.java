package model;

/**
 * Clase que representa un Permiso en el sistema
 * Corresponde a la tabla 'permisos' en la base de datos
 */
public class Permiso {
    private int idPermiso;
    private String modulo;
    private String accion;
    private String descripcion;
    
    // Constructor vacío
    public Permiso() {
    }
    
    // Constructor con parámetros
    public Permiso(String modulo, String accion, String descripcion) {
        this.modulo = modulo;
        this.accion = accion;
        this.descripcion = descripcion;
    }
    
    // Constructor completo
    public Permiso(int idPermiso, String modulo, String accion, String descripcion) {
        this.idPermiso = idPermiso;
        this.modulo = modulo;
        this.accion = accion;
        this.descripcion = descripcion;
    }
    
    // Getters y Setters
    public int getIdPermiso() {
        return idPermiso;
    }
    
    public void setIdPermiso(int idPermiso) {
        this.idPermiso = idPermiso;
    }
    
    public String getModulo() {
        return modulo;
    }
    
    public void setModulo(String modulo) {
        this.modulo = modulo;
    }
    
    public String getAccion() {
        return accion;
    }
    
    public void setAccion(String accion) {
        this.accion = accion;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    // Método toString
    @Override
    public String toString() {
        return "Permiso{" +
                "idPermiso=" + idPermiso +
                ", modulo='" + modulo + '\'' +
                ", accion='" + accion + '\'' +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }
}