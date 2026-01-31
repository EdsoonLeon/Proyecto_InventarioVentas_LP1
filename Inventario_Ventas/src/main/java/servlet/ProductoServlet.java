package servlet;

import java.io.IOException;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import dao.ProductoDao;
import dao.CategoriaDao;
import dao.ProveedorDao;
import factory.DaoFactory;
import model.Producto;

@WebServlet("/producto/*")
public class ProductoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private ProductoDao productoDao;
	private CategoriaDao categoriaDao;
	private ProveedorDao proveedorDao;
	
	public void init(ServletConfig config) throws ServletException {
		DaoFactory daoFactory = DaoFactory.getDaoFactory(DaoFactory.MYSQL);
		productoDao = daoFactory.getProductoDao();
		categoriaDao = daoFactory.getCategoriaDao();
		proveedorDao = daoFactory.getProveedorDao();
	}
	
	protected void service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		// ========== VALIDACIÓN DE SESIÓN ==========
		HttpSession session = request.getSession(false);
		
		if (session == null || session.getAttribute("usuario") == null) {
			response.sendRedirect(request.getContextPath() + "/login");
			return;
		}
		
		// ========== VALIDACIÓN DE ROL (ADMIN Y ALMACENERO) ==========
		String rolUsuario = (String) session.getAttribute("rol");
		
		if (!"Administrador".equals(rolUsuario) && !"Almacenero".equals(rolUsuario)) {
			session.setAttribute("mensaje", "Acceso denegado. No tiene permisos para gestionar productos.");
			session.setAttribute("tipoMensaje", "error");
			response.sendRedirect(request.getContextPath() + "/dashboard");
			return;
		}
		
		// ========== RUTAS ==========
		var action = request.getPathInfo();
		
		if (action != null && !action.equals("/*")) {
			switch (action) {
				case "/listado":
					listado(request, response);
					break;
				case "/nuevo":
					nuevo(request, response);
					break;
				case "/registrar":
					registrar(request, response);
					break;
				case "/edicion":
					edicion(request, response);
					break;
				case "/actualizar":
					actualizar(request, response);
					break;
				case "/eliminar":
					eliminar(request, response);
					break;
				case "/buscar":
					buscar(request, response);
					break;
				case "/stock-bajo":
					stockBajo(request, response);
					break;
				default:
					request.getRequestDispatcher("/WEB-INF/views/error404.jsp").forward(request, response);
			}
		}
	}
	
	private void listado(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		req.setAttribute("lstProducto", productoDao.listar());
		req.getRequestDispatcher("/WEB-INF/views/producto/listado.jsp").forward(req, resp);
	}
	
	private void nuevo(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		req.setAttribute("lstCategoria", categoriaDao.listar());
		req.setAttribute("lstProveedor", proveedorDao.listar());
		req.getRequestDispatcher("/WEB-INF/views/producto/nuevo.jsp").forward(req, resp);
	}
	
	private void registrar(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		var session = req.getSession();
		
		try {
			// Obtenemos los datos del formulario
			String codigo = req.getParameter("codigo");
			String nombre = req.getParameter("nombre");
			String descripcion = req.getParameter("descripcion");
			Integer idCategoria = Integer.parseInt(req.getParameter("idCategoria"));
			Integer idProveedor = Integer.parseInt(req.getParameter("idProveedor"));
			Double precioCompra = Double.parseDouble(req.getParameter("precioCompra"));
			Double precioVenta = Double.parseDouble(req.getParameter("precioVenta"));
			Integer stockActual = Integer.parseInt(req.getParameter("stockActual"));
			Integer stockMinimo = Integer.parseInt(req.getParameter("stockMinimo"));
			Integer stockMaximo = Integer.parseInt(req.getParameter("stockMaximo"));
			String imagen = req.getParameter("imagen");
			
			// Instanciamos
			Producto producto = new Producto();
			producto.setCodigo(codigo);
			producto.setNombre(nombre);
			producto.setDescripcion(descripcion);
			producto.setIdCategoria(idCategoria);
			producto.setIdProveedor(idProveedor);
			producto.setPrecioCompra(precioCompra);
			producto.setPrecioVenta(precioVenta);
			producto.setStockActual(stockActual);
			producto.setStockMinimo(stockMinimo);
			producto.setStockMaximo(stockMaximo);
			producto.setImagen(imagen);
			producto.setEstado("activo");
			
			// Insertamos
			boolean resultado = productoDao.insertar(producto);
			
			// Enviamos mensaje en sesión
			if (resultado) {
				session.setAttribute("mensaje", "Producto registrado exitosamente");
				session.setAttribute("tipoMensaje", "success");
			} else {
				session.setAttribute("mensaje", "Error al registrar producto");
				session.setAttribute("tipoMensaje", "error");
			}
			
			// Redireccionamos
			resp.sendRedirect(req.getContextPath() + req.getServletPath() + "/listado");
			
		} catch (Exception e) {
			e.printStackTrace();
			session.setAttribute("mensaje", "Error: " + e.getMessage());
			session.setAttribute("tipoMensaje", "error");
			resp.sendRedirect(req.getContextPath() + req.getServletPath() + "/nuevo");
		}
	}
	
	private void edicion(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		Integer id = Integer.parseInt(req.getParameter("id"));
		req.setAttribute("producto", productoDao.obtener(id));
		req.setAttribute("lstCategoria", categoriaDao.listar());
		req.setAttribute("lstProveedor", proveedorDao.listar());
		req.getRequestDispatcher("/WEB-INF/views/producto/edicion.jsp").forward(req, resp);
	}
	
	private void actualizar(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		var session = req.getSession();
		
		try {
			// Obtenemos los datos del formulario
			Integer id = Integer.parseInt(req.getParameter("id"));
			String codigo = req.getParameter("codigo");
			String nombre = req.getParameter("nombre");
			String descripcion = req.getParameter("descripcion");
			Integer idCategoria = Integer.parseInt(req.getParameter("idCategoria"));
			Integer idProveedor = Integer.parseInt(req.getParameter("idProveedor"));
			Double precioCompra = Double.parseDouble(req.getParameter("precioCompra"));
			Double precioVenta = Double.parseDouble(req.getParameter("precioVenta"));
			Integer stockMinimo = Integer.parseInt(req.getParameter("stockMinimo"));
			Integer stockMaximo = Integer.parseInt(req.getParameter("stockMaximo"));
			String imagen = req.getParameter("imagen");
			
			// Instanciamos
			Producto producto = new Producto();
			producto.setIdProducto(id);
			producto.setCodigo(codigo);
			producto.setNombre(nombre);
			producto.setDescripcion(descripcion);
			producto.setIdCategoria(idCategoria);
			producto.setIdProveedor(idProveedor);
			producto.setPrecioCompra(precioCompra);
			producto.setPrecioVenta(precioVenta);
			producto.setStockMinimo(stockMinimo);
			producto.setStockMaximo(stockMaximo);
			producto.setImagen(imagen);
			
			// Actualizamos
			boolean resultado = productoDao.actualizar(producto);
			
			// Enviamos mensaje
			if (resultado) {
				session.setAttribute("mensaje", "Producto actualizado exitosamente");
				session.setAttribute("tipoMensaje", "success");
			} else {
				session.setAttribute("mensaje", "Error al actualizar producto");
				session.setAttribute("tipoMensaje", "error");
			}
			
			// Redireccionamos
			resp.sendRedirect(req.getContextPath() + req.getServletPath() + "/listado");
			
		} catch (Exception e) {
			e.printStackTrace();
			session.setAttribute("mensaje", "Error: " + e.getMessage());
			session.setAttribute("tipoMensaje", "error");
			resp.sendRedirect(req.getContextPath() + req.getServletPath() + "/listado");
		}
	}
	
	private void eliminar(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		var session = req.getSession();
		
		try {
			Integer id = Integer.parseInt(req.getParameter("id"));
			boolean resultado = productoDao.eliminar(id);
			
			if (resultado) {
				session.setAttribute("mensaje", "Producto eliminado exitosamente");
				session.setAttribute("tipoMensaje", "success");
			} else {
				session.setAttribute("mensaje", "Error al eliminar producto");
				session.setAttribute("tipoMensaje", "error");
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			session.setAttribute("mensaje", "Error: " + e.getMessage());
			session.setAttribute("tipoMensaje", "error");
		}
		
		resp.sendRedirect(req.getContextPath() + req.getServletPath() + "/listado");
	}
	
	private void buscar(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		String criterio = req.getParameter("criterio");
		req.setAttribute("lstProducto", productoDao.buscar(criterio));
		req.setAttribute("criterio", criterio);
		req.getRequestDispatcher("/WEB-INF/views/producto/listado.jsp").forward(req, resp);
	}
	
	private void stockBajo(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		req.setAttribute("lstProducto", productoDao.stockBajo());
		req.getRequestDispatcher("/WEB-INF/views/producto/stock-bajo.jsp").forward(req, resp);
	}
}