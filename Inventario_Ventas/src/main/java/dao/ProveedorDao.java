package dao;

import java.util.List;
import model.Proveedor;

public interface ProveedorDao {
    List<Proveedor> listar();
    Proveedor obtener(int id);
    boolean insertar(Proveedor proveedor);
    boolean actualizar(Proveedor proveedor);
    boolean eliminar(int id);
    Proveedor buscarPorRuc(String ruc);
}