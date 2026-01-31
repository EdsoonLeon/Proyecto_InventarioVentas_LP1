package dao.impl;

import dao.ProductoDao;
import model.Producto;
import util.MySQLConexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación de ProductoDao
 * Usa procedimientos almacenados para todas las operaciones
 */
public class ProductoDaoImpl implements ProductoDao {

    @Override
    public List<Producto> listar() {
        // Variables de inicio
        List<Producto> listado = new ArrayList<>();
        String sql = "{CALL sp_listar_productos()}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
            ResultSet rs = pstm.executeQuery();
        ) {
            while (rs.next()) {
                Producto p = new Producto();
                p.setIdProducto(rs.getInt("id_producto"));
                p.setCodigo(rs.getString("codigo"));
                p.setNombre(rs.getString("nombre"));
                p.setDescripcion(rs.getString("descripcion"));
                p.setIdCategoria(rs.getInt("id_categoria"));
                p.setIdProveedor(rs.getInt("id_proveedor"));
                p.setNombreCategoria(rs.getString("categoria"));
                p.setNombreProveedor(rs.getString("proveedor"));
                p.setPrecioCompra(rs.getDouble("precio_compra"));
                p.setPrecioVenta(rs.getDouble("precio_venta"));
                p.setStockActual(rs.getInt("stock_actual"));
                p.setStockMinimo(rs.getInt("stock_minimo"));
                p.setStockMaximo(rs.getInt("stock_maximo"));
                p.setImagen(rs.getString("imagen"));
                p.setEstado(rs.getString("estado"));
                p.setEstadoStock(rs.getString("estado_stock"));
                p.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
                p.setFechaActualizacion(rs.getTimestamp("fecha_actualizacion"));
                
                listado.add(p);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return listado;
    }

    @Override
    public Producto obtener(int id) {
        // Variables de inicio
        Producto producto = null;
        String sql = "{CALL sp_obtener_producto(?)}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
        ) {
            pstm.setInt(1, id);
            
            try (ResultSet rs = pstm.executeQuery()) {
                if (rs.next()) {
                    producto = new Producto();
                    producto.setIdProducto(rs.getInt("id_producto"));
                    producto.setCodigo(rs.getString("codigo"));
                    producto.setNombre(rs.getString("nombre"));
                    producto.setDescripcion(rs.getString("descripcion"));
                    producto.setIdCategoria(rs.getInt("id_categoria"));
                    producto.setIdProveedor(rs.getInt("id_proveedor"));
                    producto.setNombreCategoria(rs.getString("categoria"));
                    producto.setNombreProveedor(rs.getString("proveedor"));
                    producto.setPrecioCompra(rs.getDouble("precio_compra"));
                    producto.setPrecioVenta(rs.getDouble("precio_venta"));
                    producto.setStockActual(rs.getInt("stock_actual"));
                    producto.setStockMinimo(rs.getInt("stock_minimo"));
                    producto.setStockMaximo(rs.getInt("stock_maximo"));
                    producto.setImagen(rs.getString("imagen"));
                    producto.setEstado(rs.getString("estado"));
                    producto.setEstadoStock(rs.getString("estado_stock"));
                    producto.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
                    producto.setFechaActualizacion(rs.getTimestamp("fecha_actualizacion"));
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return producto;
    }

    @Override
    public boolean insertar(Producto producto) {
        // Variables de inicio
        boolean resultado = false;
        String sql = "{CALL sp_insertar_producto(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
        ) {
            pstm.setString(1, producto.getCodigo());
            pstm.setString(2, producto.getNombre());
            pstm.setString(3, producto.getDescripcion());
            pstm.setInt(4, producto.getIdCategoria());
            pstm.setInt(5, producto.getIdProveedor());
            pstm.setDouble(6, producto.getPrecioCompra());
            pstm.setDouble(7, producto.getPrecioVenta());
            pstm.setInt(8, producto.getStockActual());
            pstm.setInt(9, producto.getStockMinimo());
            pstm.setInt(10, producto.getStockMaximo());
            pstm.setString(11, producto.getImagen());
            
            pstm.execute();
            resultado = true;
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return resultado;
    }

    @Override
    public boolean actualizar(Producto producto) {
        // Variables de inicio
        boolean resultado = false;
        String sql = "{CALL sp_actualizar_producto(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
        ) {
            pstm.setInt(1, producto.getIdProducto());
            pstm.setString(2, producto.getCodigo());
            pstm.setString(3, producto.getNombre());
            pstm.setString(4, producto.getDescripcion());
            pstm.setInt(5, producto.getIdCategoria());
            pstm.setInt(6, producto.getIdProveedor());
            pstm.setDouble(7, producto.getPrecioCompra());
            pstm.setDouble(8, producto.getPrecioVenta());
            pstm.setInt(9, producto.getStockMinimo());
            pstm.setInt(10, producto.getStockMaximo());
            pstm.setString(11, producto.getImagen());
            
            pstm.execute();
            resultado = true;
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return resultado;
    }

    @Override
    public boolean eliminar(int id) {
        // Variables de inicio
        boolean resultado = false;
        String sql = "{CALL sp_eliminar_producto(?)}";
        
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
    public List<Producto> buscar(String criterio) {
        // Variables de inicio
        List<Producto> listado = new ArrayList<>();
        String sql = "{CALL sp_buscar_productos(?)}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
        ) {
            pstm.setString(1, criterio);
            
            try (ResultSet rs = pstm.executeQuery()) {
                while (rs.next()) {
                    Producto p = new Producto();
                    p.setIdProducto(rs.getInt("id_producto"));
                    p.setCodigo(rs.getString("codigo"));
                    p.setNombre(rs.getString("nombre"));
                    p.setDescripcion(rs.getString("descripcion"));
                    p.setIdCategoria(rs.getInt("id_categoria"));
                    p.setIdProveedor(rs.getInt("id_proveedor"));
                    p.setNombreCategoria(rs.getString("categoria"));
                    p.setNombreProveedor(rs.getString("proveedor"));
                    p.setPrecioCompra(rs.getDouble("precio_compra"));
                    p.setPrecioVenta(rs.getDouble("precio_venta"));
                    p.setStockActual(rs.getInt("stock_actual"));
                    p.setStockMinimo(rs.getInt("stock_minimo"));
                    p.setStockMaximo(rs.getInt("stock_maximo"));
                    p.setImagen(rs.getString("imagen"));
                    p.setEstado(rs.getString("estado"));
                    p.setEstadoStock(rs.getString("estado_stock"));
                    p.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
                    p.setFechaActualizacion(rs.getTimestamp("fecha_actualizacion"));
                    
                    listado.add(p);
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return listado;
    }

    @Override
    public List<Producto> stockBajo() {
        // Variables de inicio
        List<Producto> listado = new ArrayList<>();
        String sql = "{CALL sp_productos_stock_bajo()}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
            ResultSet rs = pstm.executeQuery();
        ) {
            while (rs.next()) {
                Producto p = new Producto();
                p.setIdProducto(rs.getInt("id_producto"));
                p.setCodigo(rs.getString("codigo"));
                p.setNombre(rs.getString("nombre"));
                p.setDescripcion(rs.getString("descripcion"));
                p.setIdCategoria(rs.getInt("id_categoria"));
                p.setIdProveedor(rs.getInt("id_proveedor"));
                p.setNombreCategoria(rs.getString("categoria"));
                p.setNombreProveedor(rs.getString("proveedor"));
                p.setPrecioCompra(rs.getDouble("precio_compra"));
                p.setPrecioVenta(rs.getDouble("precio_venta"));
                p.setStockActual(rs.getInt("stock_actual"));
                p.setStockMinimo(rs.getInt("stock_minimo"));
                p.setStockMaximo(rs.getInt("stock_maximo"));
                p.setImagen(rs.getString("imagen"));
                p.setEstado(rs.getString("estado"));
                p.setEstadoStock(rs.getString("estado_stock"));
                
                listado.add(p);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return listado;
    }
}