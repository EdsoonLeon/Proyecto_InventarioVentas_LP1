package factory;

import dao.CategoriaDao;
import dao.ClienteDao;
import dao.ProductoDao;
import dao.ProveedorDao;
import dao.UsuarioDao;
import dao.VentaDao;

public abstract class DaoFactory {
	public static final int MYSQL = 1;
	
	public abstract CategoriaDao getCategoriaDao();
	public abstract ClienteDao getClienteDao();
	public abstract ProductoDao getProductoDao();
	public abstract ProveedorDao getProveedorDao();
	public abstract UsuarioDao getUsuarioDao();
	public abstract VentaDao getVentaDao();
	

	public static DaoFactory getDaoFactory(int tipo) {
		switch (tipo) {
		case MYSQL:
			return new MySqlDaoFactory();
		default:
			return null;
		}
	}
}
