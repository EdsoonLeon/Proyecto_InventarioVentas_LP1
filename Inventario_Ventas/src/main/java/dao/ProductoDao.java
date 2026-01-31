package dao;

import java.util.List;

import model.Producto;

public interface ProductoDao {
	 List<Producto> listar();
	 Producto obtener(int id);
	 boolean insertar(Producto producto);
	 boolean actualizar(Producto producto);
	 boolean eliminar(int id);
	 List<Producto> buscar(String criterio);
	 List<Producto> stockBajo();
}
