package dao.impl;

import dao.ProveedorDao;
import model.Proveedor;
import util.MySQLConexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación de ProveedorDao
 * Usa procedimientos almacenados para todas las operaciones
 */
public class ProveedorDaoImpl implements ProveedorDao {

    @Override
    public List<Proveedor> listar() {
        // Variables de inicio
        List<Proveedor> listado = new ArrayList<>();
        String sql = "{CALL sp_listar_proveedores()}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
            ResultSet rs = pstm.executeQuery();
        ) {
            while (rs.next()) {
                Proveedor p = new Proveedor();
                p.setIdProveedor(rs.getInt("id_proveedor"));
                p.setNombre(rs.getString("nombre"));
                p.setRuc(rs.getString("ruc"));
                p.setDireccion(rs.getString("direccion"));
                p.setTelefono(rs.getString("telefono"));
                p.setEmail(rs.getString("email"));
                p.setContactoNombre(rs.getString("contacto_nombre"));
                p.setContactoTelefono(rs.getString("contacto_telefono"));
                p.setEstado(rs.getString("estado"));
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
    public Proveedor obtener(int id) {
        // Variables de inicio
        Proveedor proveedor = null;
        String sql = "{CALL sp_obtener_proveedor(?)}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
        ) {
            pstm.setInt(1, id);
            
            try (ResultSet rs = pstm.executeQuery()) {
                if (rs.next()) {
                    proveedor = new Proveedor();
                    proveedor.setIdProveedor(rs.getInt("id_proveedor"));
                    proveedor.setNombre(rs.getString("nombre"));
                    proveedor.setRuc(rs.getString("ruc"));
                    proveedor.setDireccion(rs.getString("direccion"));
                    proveedor.setTelefono(rs.getString("telefono"));
                    proveedor.setEmail(rs.getString("email"));
                    proveedor.setContactoNombre(rs.getString("contacto_nombre"));
                    proveedor.setContactoTelefono(rs.getString("contacto_telefono"));
                    proveedor.setEstado(rs.getString("estado"));
                    proveedor.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
                    proveedor.setFechaActualizacion(rs.getTimestamp("fecha_actualizacion"));
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return proveedor;
    }

    @Override
    public boolean insertar(Proveedor proveedor) {
        // Variables de inicio
        boolean resultado = false;
        String sql = "{CALL sp_insertar_proveedor(?, ?, ?, ?, ?, ?, ?)}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
        ) {
            pstm.setString(1, proveedor.getNombre());
            pstm.setString(2, proveedor.getRuc());
            pstm.setString(3, proveedor.getDireccion());
            pstm.setString(4, proveedor.getTelefono());
            pstm.setString(5, proveedor.getEmail());
            pstm.setString(6, proveedor.getContactoNombre());
            pstm.setString(7, proveedor.getContactoTelefono());
            
            pstm.execute();
            resultado = true;
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return resultado;
    }

    @Override
    public boolean actualizar(Proveedor proveedor) {
        // Variables de inicio
        boolean resultado = false;
        String sql = "{CALL sp_actualizar_proveedor(?, ?, ?, ?, ?, ?, ?, ?)}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
        ) {
            pstm.setInt(1, proveedor.getIdProveedor());
            pstm.setString(2, proveedor.getNombre());
            pstm.setString(3, proveedor.getRuc());
            pstm.setString(4, proveedor.getDireccion());
            pstm.setString(5, proveedor.getTelefono());
            pstm.setString(6, proveedor.getEmail());
            pstm.setString(7, proveedor.getContactoNombre());
            pstm.setString(8, proveedor.getContactoTelefono());
            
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
        String sql = "{CALL sp_eliminar_proveedor(?)}";
        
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
    public Proveedor buscarPorRuc(String ruc) {
        // Variables de inicio
        Proveedor proveedor = null;
        String sql = "SELECT * FROM proveedores WHERE ruc = ? AND estado = 'activo'";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            PreparedStatement pstm = conexion.prepareStatement(sql);
        ) {
            pstm.setString(1, ruc);
            
            try (ResultSet rs = pstm.executeQuery()) {
                if (rs.next()) {
                    proveedor = new Proveedor();
                    proveedor.setIdProveedor(rs.getInt("id_proveedor"));
                    proveedor.setNombre(rs.getString("nombre"));
                    proveedor.setRuc(rs.getString("ruc"));
                    proveedor.setDireccion(rs.getString("direccion"));
                    proveedor.setTelefono(rs.getString("telefono"));
                    proveedor.setEmail(rs.getString("email"));
                    proveedor.setContactoNombre(rs.getString("contacto_nombre"));
                    proveedor.setContactoTelefono(rs.getString("contacto_telefono"));
                    proveedor.setEstado(rs.getString("estado"));
                    proveedor.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
                    proveedor.setFechaActualizacion(rs.getTimestamp("fecha_actualizacion"));
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return proveedor;
    }
}