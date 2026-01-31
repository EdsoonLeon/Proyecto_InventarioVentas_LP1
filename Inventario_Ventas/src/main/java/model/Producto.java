package model;

import java.sql.Timestamp;

/**
 * Clase que representa un Producto
 * Corresponde a la tabla 'productos' en la base de datos
 */
public class Producto {
    private int idProducto;
    private String codigo;
    private String nombre;
    private String descripcion;
    private int idCategoria;
    private int idProveedor;
    private double precioCompra;
    private double precioVenta;
    private int stockActual;
    private int stockMinimo;
    private int stockMaximo;
    private String imagen;
    private String estado;
    private Timestamp fechaCreacion;
    private Timestamp fechaActualizacion;
    
    // Relaciones con otras entidades
    private Categoria categoria;
    private Proveedor proveedor;
    
    // Campos adicionales para consultas
    private String nombreCategoria;
    private String nombreProveedor;
    private String estadoStock;  // "Bajo", "Normal", "Alto"
    
    // Constructor vacío
    public Producto() {
    }
    
    // Constructor con parámetros principales
    public Producto(String codigo, String nombre, int idCategoria, double precioCompra, 
                    double precioVenta, int stockActual) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.idCategoria = idCategoria;
        this.precioCompra = precioCompra;
        this.precioVenta = precioVenta;
        this.stockActual = stockActual;
        this.estado = "activo";
    }
    
    // Constructor completo
    public Producto(int idProducto, String codigo, String nombre, String descripcion,
                    int idCategoria, int idProveedor, double precioCompra, double precioVenta,
                    int stockActual, int stockMinimo, int stockMaximo, String imagen, String estado) {
        this.idProducto = idProducto;
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.idCategoria = idCategoria;
        this.idProveedor = idProveedor;
        this.precioCompra = precioCompra;
        this.precioVenta = precioVenta;
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo;
        this.stockMaximo = stockMaximo;
        this.imagen = imagen;
        this.estado = estado;
    }
    
    // Getters y Setters
    public int getIdProducto() {
        return idProducto;
    }
    
    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }
    
    public String getCodigo() {
        return codigo;
    }
    
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public int getIdCategoria() {
        return idCategoria;
    }
    
    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }
    
    public int getIdProveedor() {
        return idProveedor;
    }
    
    public void setIdProveedor(int idProveedor) {
        this.idProveedor = idProveedor;
    }
    
    public double getPrecioCompra() {
        return precioCompra;
    }
    
    public void setPrecioCompra(double precioCompra) {
        this.precioCompra = precioCompra;
    }
    
    public double getPrecioVenta() {
        return precioVenta;
    }
    
    public void setPrecioVenta(double precioVenta) {
        this.precioVenta = precioVenta;
    }
    
    public int getStockActual() {
        return stockActual;
    }
    
    public void setStockActual(int stockActual) {
        this.stockActual = stockActual;
    }
    
    public int getStockMinimo() {
        return stockMinimo;
    }
    
    public void setStockMinimo(int stockMinimo) {
        this.stockMinimo = stockMinimo;
    }
    
    public int getStockMaximo() {
        return stockMaximo;
    }
    
    public void setStockMaximo(int stockMaximo) {
        this.stockMaximo = stockMaximo;
    }
    
    public String getImagen() {
        return imagen;
    }
    
    public void setImagen(String imagen) {
        this.imagen = imagen;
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
    
    public Categoria getCategoria() {
        return categoria;
    }
    
    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
    
    public Proveedor getProveedor() {
        return proveedor;
    }
    
    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }
    
    public String getNombreCategoria() {
        return nombreCategoria;
    }
    
    public void setNombreCategoria(String nombreCategoria) {
        this.nombreCategoria = nombreCategoria;
    }
    
    public String getNombreProveedor() {
        return nombreProveedor;
    }
    
    public void setNombreProveedor(String nombreProveedor) {
        this.nombreProveedor = nombreProveedor;
    }
    
    public String getEstadoStock() {
        return estadoStock;
    }
    
    public void setEstadoStock(String estadoStock) {
        this.estadoStock = estadoStock;
    }
    
    // Métodos de utilidad
    public boolean estaActivo() {
        return "activo".equals(estado);
    }
    
    public boolean tieneStockBajo() {
        return stockActual <= stockMinimo;
    }
    
    public boolean tieneStockAlto() {
        return stockActual >= stockMaximo;
    }
    
    public double calcularGanancia() {
        return precioVenta - precioCompra;
    }
    
    public double calcularPorcentajeGanancia() {
        if (precioCompra == 0) return 0;
        return ((precioVenta - precioCompra) / precioCompra) * 100;
    }
    
    public double calcularValorInventario() {
        return stockActual * precioCompra;
    }
    
    public boolean tieneStock() {
        return stockActual > 0;
    }
    
    public int getUnidadesFaltantes() {
        if (stockActual < stockMinimo) {
            return stockMinimo - stockActual;
        }
        return 0;
    }
    
    @Override
    public String toString() {
        return "Producto{" +
                "idProducto=" + idProducto +
                ", codigo='" + codigo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", precioVenta=" + precioVenta +
                ", stockActual=" + stockActual +
                ", estado='" + estado + '\'' +
                '}';
    }
}