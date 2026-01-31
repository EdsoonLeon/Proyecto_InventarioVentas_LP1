package dao.impl;

import dao.UsuarioDao;
import model.Usuario;
import model.Permiso;
import util.MySQLConexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación de UsuarioDao
 * Usa procedimientos almacenados para todas las operaciones
 */
public class UsuarioDaoImpl implements UsuarioDao {

    @Override
    public Usuario validarLogin(String username, String password) {
        // Variables de inicio
        Usuario usuario = null;
        String sql = "{CALL sp_validar_login(?, ?)}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
        ) {
            pstm.setString(1, username);
            pstm.setString(2, password);
            
            try (ResultSet rs = pstm.executeQuery()) {
                if (rs.next()) {
                    usuario = new Usuario();
                    usuario.setIdUsuario(rs.getInt("id_usuario"));
                    usuario.setUsername(rs.getString("username"));
                    usuario.setNombres(rs.getString("nombres"));
                    usuario.setApellidos(rs.getString("apellidos"));
                    usuario.setEmail(rs.getString("email"));
                    usuario.setIdRol(rs.getInt("id_rol"));
                    // Comentar o eliminar esta línea temporalmente
                    usuario.setNombreRol(rs.getString("nombre_rol"));
                    usuario.setEstado(rs.getString("estado"));
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return usuario;
    }

    @Override
    public List<Usuario> listar() {
        // Variables de inicio
        List<Usuario> listado = new ArrayList<>();
        String sql = "{CALL sp_listar_usuarios()}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
            ResultSet rs = pstm.executeQuery();
        ) {
            while (rs.next()) {
                Usuario u = new Usuario();
                u.setIdUsuario(rs.getInt("id_usuario"));
                u.setUsername(rs.getString("username"));
                u.setNombres(rs.getString("nombres"));
                u.setApellidos(rs.getString("apellidos"));
                u.setEmail(rs.getString("email"));
                u.setIdRol(rs.getInt("id_rol"));
                u.setNombreRol(rs.getString("nombre_rol"));
                u.setEstado(rs.getString("estado"));
                u.setUltimoAcceso(rs.getTimestamp("ultimo_acceso"));
                u.setIntentosFallidos(rs.getInt("intentos_fallidos"));
                u.setBloqueadoHasta(rs.getTimestamp("bloqueado_hasta"));
                u.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
                
                listado.add(u);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return listado;
    }

    @Override
    public Usuario obtener(int id) {
        // Variables de inicio
        Usuario usuario = null;
        String sql = "{CALL sp_obtener_usuario(?)}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
        ) {
            pstm.setInt(1, id);
            
            try (ResultSet rs = pstm.executeQuery()) {
                if (rs.next()) {
                    usuario = new Usuario();
                    usuario.setIdUsuario(rs.getInt("id_usuario"));
                    usuario.setUsername(rs.getString("username"));
                    usuario.setNombres(rs.getString("nombres"));
                    usuario.setApellidos(rs.getString("apellidos"));
                    usuario.setEmail(rs.getString("email"));
                    usuario.setIdRol(rs.getInt("id_rol"));
                    usuario.setNombreRol(rs.getString("nombre_rol"));
                    usuario.setEstado(rs.getString("estado"));
                    usuario.setUltimoAcceso(rs.getTimestamp("ultimo_acceso"));
                    usuario.setIntentosFallidos(rs.getInt("intentos_fallidos"));
                    usuario.setBloqueadoHasta(rs.getTimestamp("bloqueado_hasta"));
                    usuario.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return usuario;
    }

    @Override
    public boolean insertar(Usuario usuario) {
        // Variables de inicio
        boolean resultado = false;
        String sql = "{CALL sp_insertar_usuario(?, ?, ?, ?, ?, ?)}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
        ) {
            pstm.setString(1, usuario.getUsername());
            pstm.setString(2, usuario.getPassword());
            pstm.setString(3, usuario.getNombres());
            pstm.setString(4, usuario.getApellidos());
            pstm.setString(5, usuario.getEmail());
            pstm.setInt(6, usuario.getIdRol());
            
            pstm.execute();
            resultado = true;
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return resultado;
    }

    @Override
    public boolean actualizar(Usuario usuario) {
        // Variables de inicio
        boolean resultado = false;
        String sql = "{CALL sp_actualizar_usuario(?, ?, ?, ?, ?, ?)}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
        ) {
            pstm.setInt(1, usuario.getIdUsuario());
            pstm.setString(2, usuario.getUsername());
            pstm.setString(3, usuario.getNombres());
            pstm.setString(4, usuario.getApellidos());
            pstm.setString(5, usuario.getEmail());
            pstm.setInt(6, usuario.getIdRol());
            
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
        String sql = "{CALL sp_eliminar_usuario(?)}";
        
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
    public List<Permiso> obtenerPermisos(int idUsuario) {
        // Variables de inicio
        List<Permiso> listado = new ArrayList<>();
        String sql = "{CALL sp_obtener_permisos_usuario(?)}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
        ) {
            pstm.setInt(1, idUsuario);
            
            try (ResultSet rs = pstm.executeQuery()) {
                while (rs.next()) {
                    Permiso p = new Permiso();
                    p.setIdPermiso(rs.getInt("id_permiso"));
                    p.setModulo(rs.getString("modulo"));
                    p.setAccion(rs.getString("accion"));
                    p.setDescripcion(rs.getString("descripcion"));
                    
                    listado.add(p);
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return listado;
    }

    @Override
    public boolean tienePermiso(int idUsuario, String modulo, String accion) {
        // Variables de inicio
        boolean tienePermiso = false;
        String sql = "{CALL sp_verificar_permiso(?, ?, ?)}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
        ) {
            pstm.setInt(1, idUsuario);
            pstm.setString(2, modulo);
            pstm.setString(3, accion);
            
            try (ResultSet rs = pstm.executeQuery()) {
                if (rs.next()) {
                    tienePermiso = rs.getInt("tiene_permiso") > 0;
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return tienePermiso;
    }
}