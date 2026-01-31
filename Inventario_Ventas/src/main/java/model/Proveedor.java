package model;

import java.sql.Timestamp;

/**
 * Clase que representa un Proveedor
 * Corresponde a la tabla 'proveedores' en la base de datos
 */
public class Proveedor {
    private int idProveedor;
    private String nombre;
    private String ruc;
    private String direccion;
    private String telefono;
    private String email;
    private String contactoNombre;
    private String contactoTelefono;
    private String estado;
    private Timestamp fechaCreacion;
    private Timestamp fechaActualizacion;
    
    // Constructor vacío
    public Proveedor() {
    }
    
    // Constructor con parámetros principales
    public Proveedor(String nombre, String ruc, String telefono, String email) {
        this.nombre = nombre;
        this.ruc = ruc;
        this.telefono = telefono;
        this.email = email;
        this.estado = "activo";
    }
    
    // Constructor completo
    public Proveedor(int idProveedor, String nombre, String ruc, String direccion, 
                     String telefono, String email, String contactoNombre, 
                     String contactoTelefono, String estado) {
        this.idProveedor = idProveedor;
        this.nombre = nombre;
        this.ruc = ruc;
        this.direccion = direccion;
        this.telefono = telefono;
        this.email = email;
        this.contactoNombre = contactoNombre;
        this.contactoTelefono = contactoTelefono;
        this.estado = estado;
    }
    
    // Getters y Setters
    public int getIdProveedor() {
        return idProveedor;
    }
    
    public void setIdProveedor(int idProveedor) {
        this.idProveedor = idProveedor;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getRuc() {
        return ruc;
    }
    
    public void setRuc(String ruc) {
        this.ruc = ruc;
    }
    
    public String getDireccion() {
        return direccion;
    }
    
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    
    public String getTelefono() {
        return telefono;
    }
    
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getContactoNombre() {
        return contactoNombre;
    }
    
    public void setContactoNombre(String contactoNombre) {
        this.contactoNombre = contactoNombre;
    }
    
    public String getContactoTelefono() {
        return contactoTelefono;
    }
    
    public void setContactoTelefono(String contactoTelefono) {
        this.contactoTelefono = contactoTelefono;
    }
    
    public String getEstado() {
        return estado;
    }
    
    public void setEstado(String estado) {
        this.estado = estado;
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
    
    // Métodos de utilidad
    public boolean estaActivo() {
        return "activo".equals(estado);
    }
    
    @Override
    public String toString() {
        return "Proveedor{" +
                "idProveedor=" + idProveedor +
                ", nombre='" + nombre + '\'' +
                ", ruc='" + ruc + '\'' +
                ", telefono='" + telefono + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
}