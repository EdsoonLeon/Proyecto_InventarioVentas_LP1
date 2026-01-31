package model;

import java.sql.Timestamp;

/**
 * Clase que representa un Cliente del sistema
 * Puede ser un cliente individual (persona) o una empresa
 */
public class Cliente {
    
    // Atributos de la clase
    private int idCliente;
    private String tipoDocumento;      // DNI, RUC, Pasaporte
    private String numeroDocumento;
    private String nombres;            // Para personas
    private String apellidos;          // Para personas
    private String razonSocial;        // Para empresas
    private String direccion;
    private String telefono;
    private String email;
    private String tipoCliente;        // "individual" o "empresa"
    private String estado;             // "activo" o "inactivo"
    private Timestamp fechaCreacion;
    private Timestamp fechaActualizacion;
    
    // ========================================
    // CONSTRUCTORES
    // ========================================
    
    /**
     * Constructor vacío
     * Se usa cuando vas a crear un cliente usando setters
     */
    public Cliente() {
    }
    
    /**
     * Constructor completo
     * Se usa principalmente cuando traes datos de la base de datos
     */
    public Cliente(int idCliente, String tipoDocumento, String numeroDocumento,
                   String nombres, String apellidos, String razonSocial, String direccion,
                   String telefono, String email, String tipoCliente, String estado) {
        this.idCliente = idCliente;
        this.tipoDocumento = tipoDocumento;
        this.numeroDocumento = numeroDocumento;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.razonSocial = razonSocial;
        this.direccion = direccion;
        this.telefono = telefono;
        this.email = email;
        this.tipoCliente = tipoCliente;
        this.estado = estado;
    }
    
    // ========================================
    // GETTERS Y SETTERS
    // ========================================
    
    public int getIdCliente() {
        return idCliente;
    }
    
    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }
    
    public String getTipoDocumento() {
        return tipoDocumento;
    }
    
    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }
    
    public String getNumeroDocumento() {
        return numeroDocumento;
    }
    
    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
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
    
    public String getRazonSocial() {
        return razonSocial;
    }
    
    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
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
    
    public String getTipoCliente() {
        return tipoCliente;
    }
    
    public void setTipoCliente(String tipoCliente) {
        this.tipoCliente = tipoCliente;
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
    
    // ========================================
    // METODOS DE UTILIDAD
    // ========================================
    
    /**
     * Verifica si el cliente está activo
     * @return true si el estado es "activo"
     */
    public boolean estaActivo() {
        return "activo".equals(estado);
    }
    
    /**
     * Verifica si el cliente es una empresa
     * @return true si tipoCliente es "empresa"
     */
    public boolean esEmpresa() {
        return "empresa".equals(tipoCliente);
    }
    
    /**
     * Verifica si el cliente es una persona individual
     * @return true si tipoCliente es "individual"
     */
    public boolean esIndividual() {
        return "individual".equals(tipoCliente);
    }
    
    /**
     * Obtiene el nombre completo del cliente
     * Si es empresa, retorna la razón social
     * Si es individual, retorna nombres + apellidos
     * @return Nombre completo o razón social
     */
    public String getNombreCompleto() {
        if (esEmpresa()) {
            return razonSocial;
        } else {
            return nombres + " " + (apellidos != null ? apellidos : "");
        }
    }
    
    /**
     * Obtiene el documento completo con formato
     * Ejemplo: "DNI: 12345678" o "RUC: 20123456789"
     * @return Tipo de documento + número
     */
    public String getDocumentoCompleto() {
        return tipoDocumento + ": " + numeroDocumento;
    }
    
    /**
     * Representación en texto del cliente para debug
     */
    @Override
    public String toString() {
        return "Cliente{" +
                "idCliente=" + idCliente +
                ", tipoDocumento='" + tipoDocumento + '\'' +
                ", numeroDocumento='" + numeroDocumento + '\'' +
                ", nombreCompleto='" + getNombreCompleto() + '\'' +
                ", tipoCliente='" + tipoCliente + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
}