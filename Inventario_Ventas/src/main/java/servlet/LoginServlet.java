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

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private UsuarioDao usuarioDao;
	
	public void init(ServletConfig config) throws ServletException {
		DaoFactory daoFactory = DaoFactory.getDaoFactory(DaoFactory.MYSQL);
		usuarioDao = daoFactory.getUsuarioDao();
	}
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		// Mostrar formulario de login
		request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		String action = request.getParameter("action");
		
		if ("logout".equals(action)) {
			logout(request, response);
		} else {
			login(request, response);
		}
	}
	
	private void login(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		
		String username = req.getParameter("username");
		String password = req.getParameter("password");
		
		try {
			// Validar credenciales
			Usuario usuario = usuarioDao.validarLogin(username, password);
			
			if (usuario != null && usuario.estaActivo()) {
				// Login exitoso
				HttpSession session = req.getSession();
				session.setAttribute("usuario", usuario);
				session.setAttribute("permisos", usuarioDao.obtenerPermisos(usuario.getIdUsuario()));
				
				// ========== IMPORTANTE: GUARDAR EL ROL EN LA SESIÓN ==========
				session.setAttribute("rol", usuario.getNombreRol());
				session.setAttribute("idUsuario", usuario.getIdUsuario());
				
				// ========== REDIRIGIR SEGÚN EL ROL ==========
				String rolUsuario = usuario.getNombreRol();
				
				if ("Almacenero".equals(rolUsuario)) {
					// Almacenero va directo a productos
					resp.sendRedirect(req.getContextPath() + "/producto/listado");
				} else {
					// Admin y Vendedor van al dashboard
					resp.sendRedirect(req.getContextPath() + "/dashboard");
				}
				
			} else {
				// Credenciales inválidas
				req.setAttribute("error", "Usuario o contraseña incorrectos");
				req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			req.setAttribute("error", "Error al iniciar sesión: " + e.getMessage());
			req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
		}
	}
	
	private void logout(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		
		// Invalidar sesión
		HttpSession session = req.getSession(false);
		if (session != null) {
			session.invalidate();
		}
		
		// Redirigir al login
		resp.sendRedirect(req.getContextPath() + "/login");
	}
}