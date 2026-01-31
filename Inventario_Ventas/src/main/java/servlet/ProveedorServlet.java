package servlet;

import java.io.IOException;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import dao.ProveedorDao;
import factory.DaoFactory;
import model.Proveedor;

@WebServlet("/proveedor/*")
public class ProveedorServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private ProveedorDao proveedorDao;
	
	public void init(ServletConfig config) throws ServletException {
		DaoFactory daoFactory = DaoFactory.getDaoFactory(DaoFactory.MYSQL);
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
			session.setAttribute("mensaje", "Acceso denegado. No tiene permisos para gestionar proveedores.");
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
				default:
					request.getRequestDispatcher("/WEB-INF/views/error404.jsp").forward(request, response);
			}
		}
	}
	
	private void listado(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		req.setAttribute("lstProveedor", proveedorDao.listar());
		req.getRequestDispatcher("/WEB-INF/views/proveedor/listado.jsp").forward(req, resp);
	}
	
	private void nuevo(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		req.getRequestDispatcher("/WEB-INF/views/proveedor/nuevo.jsp").forward(req, resp);
	}
	
	private void registrar(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		var session = req.getSession();
		
		try {
			String nombre = req.getParameter("nombre");
			String ruc = req.getParameter("ruc");
			String direccion = req.getParameter("direccion");
			String telefono = req.getParameter("telefono");
			String email = req.getParameter("email");
			String contactoNombre = req.getParameter("contactoNombre");
			String contactoTelefono = req.getParameter("contactoTelefono");
			
			Proveedor proveedor = new Proveedor();
			proveedor.setNombre(nombre);
			proveedor.setRuc(ruc);
			proveedor.setDireccion(direccion);
			proveedor.setTelefono(telefono);
			proveedor.setEmail(email);
			proveedor.setContactoNombre(contactoNombre);
			proveedor.setContactoTelefono(contactoTelefono);
			proveedor.setEstado("activo");
			
			boolean resultado = proveedorDao.insertar(proveedor);
			
			if (resultado) {
				session.setAttribute("mensaje", "Proveedor registrado exitosamente");
				session.setAttribute("tipoMensaje", "success");
			} else {
				session.setAttribute("mensaje", "Error al registrar proveedor");
				session.setAttribute("tipoMensaje", "error");
			}
			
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
		req.setAttribute("proveedor", proveedorDao.obtener(id));
		req.getRequestDispatcher("/WEB-INF/views/proveedor/edicion.jsp").forward(req, resp);
	}
	
	private void actualizar(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		var session = req.getSession();
		
		try {
			Integer id = Integer.parseInt(req.getParameter("id"));
			String nombre = req.getParameter("nombre");
			String ruc = req.getParameter("ruc");
			String direccion = req.getParameter("direccion");
			String telefono = req.getParameter("telefono");
			String email = req.getParameter("email");
			String contactoNombre = req.getParameter("contactoNombre");
			String contactoTelefono = req.getParameter("contactoTelefono");
			
			Proveedor proveedor = new Proveedor();
			proveedor.setIdProveedor(id);
			proveedor.setNombre(nombre);
			proveedor.setRuc(ruc);
			proveedor.setDireccion(direccion);
			proveedor.setTelefono(telefono);
			proveedor.setEmail(email);
			proveedor.setContactoNombre(contactoNombre);
			proveedor.setContactoTelefono(contactoTelefono);
			
			boolean resultado = proveedorDao.actualizar(proveedor);
			
			if (resultado) {
				session.setAttribute("mensaje", "Proveedor actualizado exitosamente");
				session.setAttribute("tipoMensaje", "success");
			} else {
				session.setAttribute("mensaje", "Error al actualizar proveedor");
				session.setAttribute("tipoMensaje", "error");
			}
			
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
			boolean resultado = proveedorDao.eliminar(id);
			
			if (resultado) {
				session.setAttribute("mensaje", "Proveedor eliminado exitosamente");
				session.setAttribute("tipoMensaje", "success");
			} else {
				session.setAttribute("mensaje", "Error al eliminar proveedor");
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
		String ruc = req.getParameter("ruc");
		Proveedor proveedor = proveedorDao.buscarPorRuc(ruc);
		req.setAttribute("proveedor", proveedor);
		req.getRequestDispatcher("/WEB-INF/views/proveedor/resultado-busqueda.jsp").forward(req, resp);
	}
}