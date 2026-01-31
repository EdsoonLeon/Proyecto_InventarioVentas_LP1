package dao.impl;

import dao.VentaDao;
import model.Venta;
import model.DetalleVenta;
import util.MySQLConexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;

/**
 * Implementación de VentaDao
 * Usa procedimientos almacenados para todas las operaciones
 */
public class VentaDaoImpl implements VentaDao {

    @Override
    public List<Venta> listar() {
        // Variables de inicio
        List<Venta> listado = new ArrayList<>();
        String sql = "{CALL sp_listar_ventas()}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
            ResultSet rs = pstm.executeQuery();
        ) {
            while (rs.next()) {
                Venta v = new Venta();
                v.setIdVenta(rs.getInt("id_venta"));
                v.setNumeroVenta(rs.getString("numero_venta"));
                v.setIdCliente(rs.getInt("id_cliente"));
                v.setIdUsuario(rs.getInt("id_usuario"));
                v.setNombreCliente(rs.getString("cliente"));
                v.setDocumentoCliente(rs.getString("documento_cliente"));
                v.setNombreVendedor(rs.getString("vendedor"));
                v.setFechaVenta(rs.getTimestamp("fecha_venta"));
                v.setTipoComprobante(rs.getString("tipo_comprobante"));
                v.setSerieComprobante(rs.getString("serie_comprobante"));
                v.setNumeroComprobante(rs.getString("numero_comprobante"));
                v.setSubtotal(rs.getDouble("subtotal"));
                v.setIgv(rs.getDouble("igv"));
                v.setDescuento(rs.getDouble("descuento"));
                v.setTotal(rs.getDouble("total"));
                v.setMetodoPago(rs.getString("metodo_pago"));
                v.setEstado(rs.getString("estado"));
                v.setObservaciones(rs.getString("observaciones"));
                
                listado.add(v);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return listado;
    }

    @Override
    public Venta obtener(int id) {
        // Variables de inicio
        Venta venta = null;
        String sql = "{CALL sp_obtener_venta(?)}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
        ) {
            pstm.setInt(1, id);
            
            try (ResultSet rs = pstm.executeQuery()) {
                if (rs.next()) {
                    venta = new Venta();
                    venta.setIdVenta(rs.getInt("id_venta"));
                    venta.setNumeroVenta(rs.getString("numero_venta"));
                    venta.setIdCliente(rs.getInt("id_cliente"));
                    venta.setIdUsuario(rs.getInt("id_usuario"));
                    venta.setNombreCliente(rs.getString("cliente"));
                    venta.setDocumentoCliente(rs.getString("documento_cliente"));
                    venta.setNombreVendedor(rs.getString("vendedor"));
                    venta.setFechaVenta(rs.getTimestamp("fecha_venta"));
                    venta.setTipoComprobante(rs.getString("tipo_comprobante"));
                    venta.setSerieComprobante(rs.getString("serie_comprobante"));
                    venta.setNumeroComprobante(rs.getString("numero_comprobante"));
                    venta.setSubtotal(rs.getDouble("subtotal"));
                    venta.setIgv(rs.getDouble("igv"));
                    venta.setDescuento(rs.getDouble("descuento"));
                    venta.setTotal(rs.getDouble("total"));
                    venta.setMetodoPago(rs.getString("metodo_pago"));
                    venta.setEstado(rs.getString("estado"));
                    venta.setObservaciones(rs.getString("observaciones"));
                    
                    // Obtener los detalles de la venta
                    venta.setDetalles(obtenerDetalles(id));
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return venta;
    }

    @Override
    public boolean insertar(Venta venta) {
        // Variables de inicio
        boolean resultado = false;
        String sqlVenta = "{CALL sp_insertar_venta(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}";
        String sqlDetalle = "{CALL sp_insertar_detalle_venta(?, ?, ?, ?, ?)}";
        Connection conexion = null;
        
        try {
            // Obtener conexión
            conexion = MySQLConexion.getConexion();
            conexion.setAutoCommit(false);  // Iniciar transacción
            
            // 1. Insertar la venta (cabecera)
            int idVenta = 0;
            try (CallableStatement pstmVenta = conexion.prepareCall(sqlVenta)) {
                pstmVenta.setInt(1, venta.getIdCliente());
                pstmVenta.setInt(2, venta.getIdUsuario());
                pstmVenta.setString(3, venta.getTipoComprobante());
                pstmVenta.setString(4, venta.getSerieComprobante());
                pstmVenta.setString(5, venta.getNumeroComprobante());
                pstmVenta.setDouble(6, venta.getSubtotal());
                pstmVenta.setDouble(7, venta.getIgv());
                pstmVenta.setDouble(8, venta.getDescuento());
                pstmVenta.setDouble(9, venta.getTotal());
                pstmVenta.setString(10, venta.getMetodoPago());
                
                try (ResultSet rs = pstmVenta.executeQuery()) {
                    if (rs.next()) {
                        idVenta = rs.getInt("id_venta");
                    }
                }
            }
            
            // 2. Insertar los detalles de la venta
            if (idVenta > 0 && venta.getDetalles() != null) {
                for (DetalleVenta detalle : venta.getDetalles()) {
                    try (CallableStatement pstmDetalle = conexion.prepareCall(sqlDetalle)) {
                        pstmDetalle.setInt(1, idVenta);
                        pstmDetalle.setInt(2, detalle.getIdProducto());
                        pstmDetalle.setInt(3, detalle.getCantidad());
                        pstmDetalle.setDouble(4, detalle.getPrecioUnitario());
                        pstmDetalle.setDouble(5, detalle.getDescuento());
                        pstmDetalle.execute();
                    }
                }
            }
            
            // Confirmar transacción
            conexion.commit();
            resultado = true;
            
        } catch (Exception e) {
            // Revertir cambios en caso de error
            if (conexion != null) {
                try {
                    conexion.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            e.printStackTrace();
        } finally {
            if (conexion != null) {
                try {
                    conexion.setAutoCommit(true);
                    conexion.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
        
        return resultado;
    }

    @Override
    public boolean anular(int id) {
        // Variables de inicio
        boolean resultado = false;
        String sql = "{CALL sp_anular_venta(?)}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
        ) {
            pstm.setInt(1, id);
            
            pstm.execute();
            resultado = true;
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return resultado;
    }

    @Override
    public List<Venta> porFecha(Date fechaInicio, Date fechaFin) {
        // Variables de inicio
        List<Venta> listado = new ArrayList<>();
        String sql = "{CALL sp_ventas_por_periodo(?, ?)}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
        ) {
            pstm.setDate(1, new java.sql.Date(fechaInicio.getTime()));
            pstm.setDate(2, new java.sql.Date(fechaFin.getTime()));
            
            try (ResultSet rs = pstm.executeQuery()) {
                while (rs.next()) {
                    Venta v = new Venta();
                    v.setFechaVenta(rs.getTimestamp("fecha"));
                    v.setTotal(rs.getDouble("total_ventas"));
                    
                    listado.add(v);
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return listado;
    }

    @Override
    public List<DetalleVenta> obtenerDetalles(int idVenta) {
        // Variables de inicio
        List<DetalleVenta> listado = new ArrayList<>();
        String sql = "{CALL sp_obtener_detalles_venta(?)}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
        ) {
            pstm.setInt(1, idVenta);
            
            try (ResultSet rs = pstm.executeQuery()) {
                while (rs.next()) {
                    DetalleVenta d = new DetalleVenta();
                    d.setIdDetalle(rs.getInt("id_detalle"));
                    d.setIdVenta(rs.getInt("id_venta"));
                    d.setIdProducto(rs.getInt("id_producto"));
                    d.setCodigoProducto(rs.getString("codigo_producto"));
                    d.setNombreProducto(rs.getString("nombre_producto"));
                    d.setCantidad(rs.getInt("cantidad"));
                    d.setPrecioUnitario(rs.getDouble("precio_unitario"));
                    d.setDescuento(rs.getDouble("descuento"));
                    d.setSubtotal(rs.getDouble("subtotal"));
                    
                    listado.add(d);
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return listado;
    }
}