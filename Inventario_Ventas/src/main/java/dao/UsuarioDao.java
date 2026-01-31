package dao;

import java.util.List;
import model.Usuario;
import model.Permiso;

public interface UsuarioDao {
    Usuario validarLogin(String username, String password);
    List<Usuario> listar();
    Usuario obtener(int id);
    boolean insertar(Usuario usuario);
    boolean actualizar(Usuario usuario);
    boolean eliminar(int id);
    List<Permiso> obtenerPermisos(int idUsuario);
    boolean tienePermiso(int idUsuario, String modulo, String accion);
}