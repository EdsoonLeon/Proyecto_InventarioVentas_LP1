package dao.impl;

import dao.ClienteDao;
import model.Cliente;
import util.MySQLConexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación de ClienteDao
 * Usa procedimientos almacenados para todas las operaciones
 */
public class ClienteDaoImpl implements ClienteDao {

    @Override
    public List<Cliente> listar() {
        // Variables de inicio
        List<Cliente> listado = new ArrayList<>();
        String sql = "{CALL sp_listar_clientes()}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
            ResultSet rs = pstm.executeQuery();
        ) {
            while (rs.next()) {
                Cliente c = new Cliente();
                c.setIdCliente(rs.getInt("id_cliente"));
                c.setTipoDocumento(rs.getString("tipo_documento"));
                c.setNumeroDocumento(rs.getString("numero_documento"));
                c.setNombres(rs.getString("nombres"));
                c.setApellidos(rs.getString("apellidos"));
                c.setRazonSocial(rs.getString("razon_social"));
                c.setDireccion(rs.getString("direccion"));
                c.setTelefono(rs.getString("telefono"));
                c.setEmail(rs.getString("email"));
                c.setTipoCliente(rs.getString("tipo_cliente"));
                c.setEstado(rs.getString("estado"));
                c.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
                c.setFechaActualizacion(rs.getTimestamp("fecha_actualizacion"));
                
                listado.add(c);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return listado;
    }

    @Override
    public Cliente obtener(int id) {
        // Variables de inicio
        Cliente cliente = null;
        String sql = "{CALL sp_obtener_cliente(?)}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
        ) {
            pstm.setInt(1, id);
            
            try (ResultSet rs = pstm.executeQuery()) {
                if (rs.next()) {
                    cliente = new Cliente();
                    cliente.setIdCliente(rs.getInt("id_cliente"));
                    cliente.setTipoDocumento(rs.getString("tipo_documento"));
                    cliente.setNumeroDocumento(rs.getString("numero_documento"));
                    cliente.setNombres(rs.getString("nombres"));
                    cliente.setApellidos(rs.getString("apellidos"));
                    cliente.setRazonSocial(rs.getString("razon_social"));
                    cliente.setDireccion(rs.getString("direccion"));
                    cliente.setTelefono(rs.getString("telefono"));
                    cliente.setEmail(rs.getString("email"));
                    cliente.setTipoCliente(rs.getString("tipo_cliente"));
                    cliente.setEstado(rs.getString("estado"));
                    cliente.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
                    cliente.setFechaActualizacion(rs.getTimestamp("fecha_actualizacion"));
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return cliente;
    }

    @Override
    public boolean insertar(Cliente cliente) {
        // Variables de inicio
        boolean resultado = false;
        String sql = "{CALL sp_insertar_cliente(?, ?, ?, ?, ?, ?, ?, ?)}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
        ) {
            pstm.setString(1, cliente.getTipoDocumento());
            pstm.setString(2, cliente.getNumeroDocumento());
            pstm.setString(3, cliente.getNombres());
            pstm.setString(4, cliente.getApellidos());
            pstm.setString(5, cliente.getRazonSocial());
            pstm.setString(6, cliente.getDireccion());
            pstm.setString(7, cliente.getTelefono());
            pstm.setString(8, cliente.getEmail());
            
            pstm.execute();
            resultado = true;
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return resultado;
    }

    @Override
    public boolean actualizar(Cliente cliente) {
        // Variables de inicio
        boolean resultado = false;
        String sql = "{CALL sp_actualizar_cliente(?, ?, ?, ?, ?, ?, ?, ?, ?)}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
        ) {
            pstm.setInt(1, cliente.getIdCliente());
            pstm.setString(2, cliente.getTipoDocumento());
            pstm.setString(3, cliente.getNumeroDocumento());
            pstm.setString(4, cliente.getNombres());
            pstm.setString(5, cliente.getApellidos());
            pstm.setString(6, cliente.getRazonSocial());
            pstm.setString(7, cliente.getDireccion());
            pstm.setString(8, cliente.getTelefono());
            pstm.setString(9, cliente.getEmail());
            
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
        String sql = "{CALL sp_eliminar_cliente(?)}";
        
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
    public Cliente buscarPorDocumento(String numeroDocumento) {
        // Variables de inicio
        Cliente cliente = null;
        String sql = "SELECT * FROM clientes WHERE numero_documento = ? AND estado = 'activo'";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            PreparedStatement pstm = conexion.prepareStatement(sql);
        ) {
            pstm.setString(1, numeroDocumento);
            
            try (ResultSet rs = pstm.executeQuery()) {
                if (rs.next()) {
                    cliente = new Cliente();
                    cliente.setIdCliente(rs.getInt("id_cliente"));
                    cliente.setTipoDocumento(rs.getString("tipo_documento"));
                    cliente.setNumeroDocumento(rs.getString("numero_documento"));
                    cliente.setNombres(rs.getString("nombres"));
                    cliente.setApellidos(rs.getString("apellidos"));
                    cliente.setRazonSocial(rs.getString("razon_social"));
                    cliente.setDireccion(rs.getString("direccion"));
                    cliente.setTelefono(rs.getString("telefono"));
                    cliente.setEmail(rs.getString("email"));
                    cliente.setTipoCliente(rs.getString("tipo_cliente"));
                    cliente.setEstado(rs.getString("estado"));
                    cliente.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
                    cliente.setFechaActualizacion(rs.getTimestamp("fecha_actualizacion"));
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return cliente;
    }
}