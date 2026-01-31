package dao;

import java.util.List;
import model.Cliente;

public interface ClienteDao {
    List<Cliente> listar();
    Cliente obtener(int id);
    boolean insertar(Cliente cliente);
    boolean actualizar(Cliente cliente);
    boolean eliminar(int id);
    Cliente buscarPorDocumento(String numeroDocumento);
}
