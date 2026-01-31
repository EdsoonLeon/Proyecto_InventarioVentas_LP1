package dao.impl;

import dao.CategoriaDao;
import model.Categoria;
import util.MySQLConexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación de CategoriaDao
 * Usa procedimientos almacenados para todas las operaciones
 */
public class CategoriaDaoImpl implements CategoriaDao {

    @Override
    public List<Categoria> listar() {
        // Variables de inicio
        List<Categoria> listado = new ArrayList<>();
        String sql = "{CALL sp_listar_categorias()}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
            ResultSet rs = pstm.executeQuery();
        ) {
            while (rs.next()) {
                Categoria c = new Categoria();
                c.setIdCategoria(rs.getInt("id_categoria"));
                c.setNombre(rs.getString("nombre"));
                c.setDescripcion(rs.getString("descripcion"));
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
    public Categoria obtener(int id) {
        // Variables de inicio
        Categoria categoria = null;
        String sql = "{CALL sp_obtener_categoria(?)}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
        ) {
            pstm.setInt(1, id);
            
            try (ResultSet rs = pstm.executeQuery()) {
                if (rs.next()) {
                    categoria = new Categoria();
                    categoria.setIdCategoria(rs.getInt("id_categoria"));
                    categoria.setNombre(rs.getString("nombre"));
                    categoria.setDescripcion(rs.getString("descripcion"));
                    categoria.setEstado(rs.getString("estado"));
                    categoria.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
                    categoria.setFechaActualizacion(rs.getTimestamp("fecha_actualizacion"));
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return categoria;
    }

    @Override
    public boolean insertar(Categoria categoria) {
        // Variables de inicio
        boolean resultado = false;
        String sql = "{CALL sp_insertar_categoria(?, ?)}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
        ) {
            pstm.setString(1, categoria.getNombre());
            pstm.setString(2, categoria.getDescripcion());
            
            pstm.execute();
            resultado = true;
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return resultado;
    }

    @Override
    public boolean actualizar(Categoria categoria) {
        // Variables de inicio
        boolean resultado = false;
        String sql = "{CALL sp_actualizar_categoria(?, ?, ?)}";
        
        // Iniciamos proceso
        try (
            Connection conexion = MySQLConexion.getConexion();
            CallableStatement pstm = conexion.prepareCall(sql);
        ) {
            pstm.setInt(1, categoria.getIdCategoria());
            pstm.setString(2, categoria.getNombre());
            pstm.setString(3, categoria.getDescripcion());
            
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
        String sql = "{CALL sp_eliminar_categoria(?)}";
        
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
}