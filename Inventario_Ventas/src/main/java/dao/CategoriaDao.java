package dao;

import java.util.List;
import model.Categoria;

public interface CategoriaDao {
    List<Categoria> listar();
    Categoria obtener(int id);
    boolean insertar(Categoria categoria);
    boolean actualizar(Categoria categoria);
    boolean eliminar(int id);
}
