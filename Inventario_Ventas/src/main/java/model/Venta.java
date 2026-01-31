package model;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa una Venta
 * Corresponde a la tabla 'ventas' en la base de datos
 */
public class Venta {
    private int idVenta;
    private String numeroVenta;
    private int idCliente;
    private int idUsuario;
    private Timestamp fechaVenta;
    private String tipoComprobante;  // boleta, factura, ticket
    private String serieComprobante;
    private String numeroComprobante;
    private double subtotal;
    private double igv;
    private double descuento;
    private double total;
    private String metodoPago;  // efectivo, tarjeta, transferencia, yape, plin
    private String estado;  // completada, anulada, pendiente
    private String observaciones;
    private Timestamp fechaCreacion;
    
    // Relaciones con otras entidades
    private Cliente cliente;
    private Usuario usuario;
    private List<DetalleVenta> detalles;
    
    // Campos adicionales para consultas
    private String nombreCliente;
    private String documentoCliente;
    private String nombreVendedor;
    
    // Constructor vacío
    public Venta() {
        this.detalles = new ArrayList<>();
    }
    
    // Constructor con parámetros principales
    public Venta(int idCliente, int idUsuario, String tipoComprobante, 
                 double subtotal, double igv, double total, String metodoPago) {
        this.idCliente = idCliente;
        this.idUsuario = idUsuario;
        this.tipoComprobante = tipoComprobante;
        this.subtotal = subtotal;
        this.igv = igv;
        this.total = total;
        this.metodoPago = metodoPago;
        this.estado = "completada";
        this.detalles = new ArrayList<>();
    }
    
    // Getters y Setters
    public int getIdVenta() {
        return idVenta;
    }
    
    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }
    
    public String getNumeroVenta() {
        return numeroVenta;
    }
    
    public void setNumeroVenta(String numeroVenta) {
        this.numeroVenta = numeroVenta;
    }
    
    public int getIdCliente() {
        return idCliente;
    }
    
    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }
    
    public int getIdUsuario() {
        return idUsuario;
    }
    
    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }
    
    public Timestamp getFechaVenta() {
        return fechaVenta;
    }
    
    public void setFechaVenta(Timestamp fechaVenta) {
        this.fechaVenta = fechaVenta;
    }
    
    public String getTipoComprobante() {
        return tipoComprobante;
    }
    
    public void setTipoComprobante(String tipoComprobante) {
        this.tipoComprobante = tipoComprobante;
    }
    
    public String getSerieComprobante() {
        return serieComprobante;
    }
    
    public void setSerieComprobante(String serieComprobante) {
        this.serieComprobante = serieComprobante;
    }
    
    public String getNumeroComprobante() {
        return numeroComprobante;
    }
    
    public void setNumeroComprobante(String numeroComprobante) {
        this.numeroComprobante = numeroComprobante;
    }
    
    public double getSubtotal() {
        return subtotal;
    }
    
    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }
    
    public double getIgv() {
        return igv;
    }
    
    public void setIgv(double igv) {
        this.igv = igv;
    }
    
    public double getDescuento() {
        return descuento;
    }
    
    public void setDescuento(double descuento) {
        this.descuento = descuento;
    }
    
    public double getTotal() {
        return total;
    }
    
    public void setTotal(double total) {
        this.total = total;
    }
    
    public String getMetodoPago() {
        return metodoPago;
    }
    
    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }
    
    public String getEstado() {
        return estado;
    }
    
    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    public String getObservaciones() {
        return observaciones;
    }
    
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
    
    public Timestamp getFechaCreacion() {
        return fechaCreacion;
    }
    
    public void setFechaCreacion(Timestamp fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
    
    public Cliente getCliente() {
        return cliente;
    }
    
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    
    public Usuario getUsuario() {
        return usuario;
    }
    
    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
    
    public List<DetalleVenta> getDetalles() {
        return detalles;
    }
    
    public void setDetalles(List<DetalleVenta> detalles) {
        this.detalles = detalles;
    }
    
    public String getNombreCliente() {
        return nombreCliente;
    }
    
    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }
    
    public String getDocumentoCliente() {
        return documentoCliente;
    }
    
    public void setDocumentoCliente(String documentoCliente) {
        this.documentoCliente = documentoCliente;
    }
    
    public String getNombreVendedor() {
        return nombreVendedor;
    }
    
    public void setNombreVendedor(String nombreVendedor) {
        this.nombreVendedor = nombreVendedor;
    }
    
    // Métodos de utilidad
    public void agregarDetalle(DetalleVenta detalle) {
        this.detalles.add(detalle);
    }
    
    public boolean estaCompletada() {
        return "completada".equals(estado);
    }
    
    public boolean estaAnulada() {
        return "anulada".equals(estado);
    }
    
    public boolean estaPendiente() {
        return "pendiente".equals(estado);
    }
    
    public int getCantidadProductos() {
        return detalles.size();
    }
    
    public int getCantidadUnidades() {
        return detalles.stream()
                .mapToInt(DetalleVenta::getCantidad)
                .sum();
    }
    
    public void calcularTotales() {
        // Calcular subtotal de los detalles
        this.subtotal = detalles.stream()
                .mapToDouble(DetalleVenta::getSubtotal)
                .sum();
        
        // Calcular IGV (18%)
        this.igv = subtotal * 0.18;
        
        // Calcular total
        this.total = subtotal + igv - descuento;
    }
    
    public String getComprobanteCompleto() {
        if (serieComprobante != null && numeroComprobante != null) {
            return serieComprobante + "-" + numeroComprobante;
        }
        return "";
    }
    
    @Override
    public String toString() {
        return "Venta{" +
                "idVenta=" + idVenta +
                ", numeroVenta='" + numeroVenta + '\'' +
                ", fechaVenta=" + fechaVenta +
                ", total=" + total +
                ", metodoPago='" + metodoPago + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
}