package factory;

import dao.CategoriaDao;
import dao.ClienteDao;
import dao.ProductoDao;
import dao.ProveedorDao;
import dao.UsuarioDao;
import dao.VentaDao;
import dao.impl.CategoriaDaoImpl;
import dao.impl.ClienteDaoImpl;
import dao.impl.ProductoDaoImpl;
import dao.impl.ProveedorDaoImpl;
import dao.impl.UsuarioDaoImpl;
import dao.impl.VentaDaoImpl;

public class MySqlDaoFactory extends DaoFactory {

	@Override
	public CategoriaDao getCategoriaDao() {
		return new CategoriaDaoImpl();
	}

	@Override
	public ClienteDao getClienteDao() {
		return new ClienteDaoImpl();
	}

	@Override
	public ProductoDao getProductoDao() {
		return new ProductoDaoImpl();
	}

	@Override
	public ProveedorDao getProveedorDao() {
		return new ProveedorDaoImpl();
	}

	@Override
	public UsuarioDao getUsuarioDao() {
		return new UsuarioDaoImpl();
	}

	@Override
	public VentaDao getVentaDao() {
		return new VentaDaoImpl();
	}

}
