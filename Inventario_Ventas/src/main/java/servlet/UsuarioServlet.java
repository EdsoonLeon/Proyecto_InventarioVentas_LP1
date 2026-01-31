package servlet;

import java.io.IOException;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import dao.UsuarioDao;
import factory.DaoFactory;
import model.Usuario;

@WebServlet("/usuario/*")
public class UsuarioServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private UsuarioDao usuarioDao;
	
	public void init(ServletConfig config) throws ServletException {
		DaoFactory daoFactory = DaoFactory.getDaoFactory(DaoFactory.MYSQL);
		usuarioDao = daoFactory.getUsuarioDao();
	}
	
	protected void service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		// ========== VALIDACIÓN DE SESIÓN ==========
		HttpSession session = request.getSession(false);
		
		if (session == null || session.getAttribute("usuario") == null) {
			response.sendRedirect(request.getContextPath() + "/login");
			return;
		}
		
		// ========== EL PERFIL ES ACCESIBLE PARA TODOS ==========
		var action = request.getPathInfo();
		
		// Si es la ruta /perfil, permitir acceso a todos los usuarios autenticados
		if ("/perfil".equals(action)) {
			perfil(request, response);
			return;
		}
		
		// ========== VALIDACIÓN DE ROL (SOLO ADMINISTRADOR) ==========
		String rolUsuario = (String) session.getAttribute("rol");
		
		if (!"Administrador".equals(rolUsuario)) {
			session.setAttribute("mensaje", "Acceso denegado. Solo administradores pueden gestionar usuarios.");
			session.setAttribute("tipoMensaje", "error");
			response.sendRedirect(request.getContextPath() + "/dashboard");
			return;
		}
		
		// ========== RUTAS ==========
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
		req.setAttribute("lstUsuario", usuarioDao.listar());
		req.getRequestDispatcher("/WEB-INF/views/usuario/listado.jsp").forward(req, resp);
	}
	
	private void nuevo(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		req.getRequestDispatcher("/WEB-INF/views/usuario/nuevo.jsp").forward(req, resp);
	}
	
	private void registrar(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		var session = req.getSession();
		
		try {
			String username = req.getParameter("username");
			String password = req.getParameter("password");
			String nombres = req.getParameter("nombres");
			String apellidos = req.getParameter("apellidos");
			String email = req.getParameter("email");
			Integer idRol = Integer.parseInt(req.getParameter("idRol"));
			
			Usuario usuario = new Usuario();
			usuario.setUsername(username);
			usuario.setPassword(password); // En producción, hashear la contraseña
			usuario.setNombres(nombres);
			usuario.setApellidos(apellidos);
			usuario.setEmail(email);
			usuario.setIdRol(idRol);
			usuario.setEstado("activo");
			
			boolean resultado = usuarioDao.insertar(usuario);
			
			if (resultado) {
				session.setAttribute("mensaje", "Usuario registrado exitosamente");
				session.setAttribute("tipoMensaje", "success");
			} else {
				session.setAttribute("mensaje", "Error al registrar usuario");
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
		req.setAttribute("usuario", usuarioDao.obtener(id));
		req.getRequestDispatcher("/WEB-INF/views/usuario/edicion.jsp").forward(req, resp);
	}
	
	private void actualizar(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		var session = req.getSession();
		
		try {
			Integer id = Integer.parseInt(req.getParameter("id"));
			String username = req.getParameter("username");
			String nombres = req.getParameter("nombres");
			String apellidos = req.getParameter("apellidos");
			String email = req.getParameter("email");
			Integer idRol = Integer.parseInt(req.getParameter("idRol"));
			
			Usuario usuario = new Usuario();
			usuario.setIdUsuario(id);
			usuario.setUsername(username);
			usuario.setNombres(nombres);
			usuario.setApellidos(apellidos);
			usuario.setEmail(email);
			usuario.setIdRol(idRol);
			
			boolean resultado = usuarioDao.actualizar(usuario);
			
			if (resultado) {
				session.setAttribute("mensaje", "Usuario actualizado exitosamente");
				session.setAttribute("tipoMensaje", "success");
			} else {
				session.setAttribute("mensaje", "Error al actualizar usuario");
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
			boolean resultado = usuarioDao.eliminar(id);
			
			if (resultado) {
				session.setAttribute("mensaje", "Usuario eliminado exitosamente");
				session.setAttribute("tipoMensaje", "success");
			} else {
				session.setAttribute("mensaje", "Error al eliminar usuario");
				session.setAttribute("tipoMensaje", "error");
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			session.setAttribute("mensaje", "Error: " + e.getMessage());
			session.setAttribute("tipoMensaje", "error");
		}
		
		resp.sendRedirect(req.getContextPath() + req.getServletPath() + "/listado");
	}
	
	private void perfil(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		var session = req.getSession();
		Usuario usuario = (Usuario) session.getAttribute("usuario");
		
		if (usuario != null) {
			req.setAttribute("usuario", usuarioDao.obtener(usuario.getIdUsuario()));
			req.setAttribute("permisos", usuarioDao.obtenerPermisos(usuario.getIdUsuario()));
			req.getRequestDispatcher("/WEB-INF/views/usuario/perfil.jsp").forward(req, resp);
		} else {
			resp.sendRedirect(req.getContextPath() + "/login");
		}
	}
}