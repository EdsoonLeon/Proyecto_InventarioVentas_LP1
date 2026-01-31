package servlet;

import java.io.IOException;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import dao.CategoriaDao;
import factory.DaoFactory;
import model.Categoria;

@WebServlet("/categoria/*")
public class CategoriaServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private CategoriaDao categoriaDao;
	
	public void init(ServletConfig config) throws ServletException {
		DaoFactory daoFactory = DaoFactory.getDaoFactory(DaoFactory.MYSQL);
		categoriaDao = daoFactory.getCategoriaDao();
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
			session.setAttribute("mensaje", "Acceso denegado. No tiene permisos para gestionar categorías.");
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
				default:
					request.getRequestDispatcher("/WEB-INF/views/error404.jsp").forward(request, response);
			}
		}
	}
	
	private void listado(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		req.setAttribute("lstCategoria", categoriaDao.listar());
		req.getRequestDispatcher("/WEB-INF/views/categoria/listado.jsp").forward(req, resp);
	}
	
	private void nuevo(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		req.getRequestDispatcher("/WEB-INF/views/categoria/nuevo.jsp").forward(req, resp);
	}
	
	private void registrar(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		var session = req.getSession();
		
		try {
			String nombre = req.getParameter("nombre");
			String descripcion = req.getParameter("descripcion");
			
			Categoria categoria = new Categoria();
			categoria.setNombre(nombre);
			categoria.setDescripcion(descripcion);
			categoria.setEstado("activo");
			
			boolean resultado = categoriaDao.insertar(categoria);
			
			if (resultado) {
				session.setAttribute("mensaje", "Categoría registrada exitosamente");
				session.setAttribute("tipoMensaje", "success");
			} else {
				session.setAttribute("mensaje", "Error al registrar categoría");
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
		req.setAttribute("categoria", categoriaDao.obtener(id));
		req.getRequestDispatcher("/WEB-INF/views/categoria/edicion.jsp").forward(req, resp);
	}
	
	private void actualizar(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		var session = req.getSession();
		
		try {
			Integer id = Integer.parseInt(req.getParameter("id"));
			String nombre = req.getParameter("nombre");
			String descripcion = req.getParameter("descripcion");
			
			Categoria categoria = new Categoria();
			categoria.setIdCategoria(id);
			categoria.setNombre(nombre);
			categoria.setDescripcion(descripcion);
			
			boolean resultado = categoriaDao.actualizar(categoria);
			
			if (resultado) {
				session.setAttribute("mensaje", "Categoría actualizada exitosamente");
				session.setAttribute("tipoMensaje", "success");
			} else {
				session.setAttribute("mensaje", "Error al actualizar categoría");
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
			boolean resultado = categoriaDao.eliminar(id);
			
			if (resultado) {
				session.setAttribute("mensaje", "Categoría eliminada exitosamente");
				session.setAttribute("tipoMensaje", "success");
			} else {
				session.setAttribute("mensaje", "Error al eliminar categoría");
				session.setAttribute("tipoMensaje", "error");
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			session.setAttribute("mensaje", "Error: " + e.getMessage());
			session.setAttribute("tipoMensaje", "error");
		}
		
		resp.sendRedirect(req.getContextPath() + req.getServletPath() + "/listado");
	}
}