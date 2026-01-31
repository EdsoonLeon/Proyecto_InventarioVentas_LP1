package servlet;

import java.io.IOException;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import dao.ClienteDao;
import factory.DaoFactory;
import model.Cliente;

@WebServlet("/cliente/*")
public class ClienteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private ClienteDao clienteDao;
	
	public void init(ServletConfig config) throws ServletException {
		DaoFactory daoFactory = DaoFactory.getDaoFactory(DaoFactory.MYSQL);
		clienteDao = daoFactory.getClienteDao();
	}
	
	protected void service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		// ========== VALIDACIÓN DE SESIÓN ==========
		HttpSession session = request.getSession(false);
		
		if (session == null || session.getAttribute("usuario") == null) {
			response.sendRedirect(request.getContextPath() + "/login");
			return;
		}
		
		// ========== VALIDACIÓN DE ROL (ADMIN Y VENDEDOR) ==========
		String rolUsuario = (String) session.getAttribute("rol");
		
		if (!"Administrador".equals(rolUsuario) && !"Vendedor".equals(rolUsuario)) {
			session.setAttribute("mensaje", "Acceso denegado. No tiene permisos para gestionar clientes.");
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
		req.setAttribute("lstCliente", clienteDao.listar());
		req.getRequestDispatcher("/WEB-INF/views/cliente/listado.jsp").forward(req, resp);
	}
	
	private void nuevo(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		req.getRequestDispatcher("/WEB-INF/views/cliente/nuevo.jsp").forward(req, resp);
	}
	
	private void registrar(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		var session = req.getSession();
		
		try {
			// Obtenemos los datos del formulario
			String tipoDocumento = req.getParameter("tipoDocumento");
			String numeroDocumento = req.getParameter("numeroDocumento");
			String nombres = req.getParameter("nombres");
			String apellidos = req.getParameter("apellidos");
			String razonSocial = req.getParameter("razonSocial");
			String direccion = req.getParameter("direccion");
			String telefono = req.getParameter("telefono");
			String email = req.getParameter("email");
			String tipoCliente = req.getParameter("tipoCliente");
			
			// Instanciamos
			Cliente cliente = new Cliente();
			cliente.setTipoDocumento(tipoDocumento);
			cliente.setNumeroDocumento(numeroDocumento);
			cliente.setNombres(nombres);
			cliente.setApellidos(apellidos);
			cliente.setRazonSocial(razonSocial);
			cliente.setDireccion(direccion);
			cliente.setTelefono(telefono);
			cliente.setEmail(email);
			cliente.setTipoCliente(tipoCliente);
			cliente.setEstado("activo");
			
			// Insertamos
			boolean resultado = clienteDao.insertar(cliente);
			
			// Enviamos mensaje
			if (resultado) {
				session.setAttribute("mensaje", "Cliente registrado exitosamente");
				session.setAttribute("tipoMensaje", "success");
			} else {
				session.setAttribute("mensaje", "Error al registrar cliente");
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
		req.setAttribute("cliente", clienteDao.obtener(id));
		req.getRequestDispatcher("/WEB-INF/views/cliente/edicion.jsp").forward(req, resp);
	}
	
	private void actualizar(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		var session = req.getSession();
		
		try {
			// Obtenemos los datos
			Integer id = Integer.parseInt(req.getParameter("id"));
			String tipoDocumento = req.getParameter("tipoDocumento");
			String numeroDocumento = req.getParameter("numeroDocumento");
			String nombres = req.getParameter("nombres");
			String apellidos = req.getParameter("apellidos");
			String razonSocial = req.getParameter("razonSocial");
			String direccion = req.getParameter("direccion");
			String telefono = req.getParameter("telefono");
			String email = req.getParameter("email");
			
			// Instanciamos
			Cliente cliente = new Cliente();
			cliente.setIdCliente(id);
			cliente.setTipoDocumento(tipoDocumento);
			cliente.setNumeroDocumento(numeroDocumento);
			cliente.setNombres(nombres);
			cliente.setApellidos(apellidos);
			cliente.setRazonSocial(razonSocial);
			cliente.setDireccion(direccion);
			cliente.setTelefono(telefono);
			cliente.setEmail(email);
			
			// Actualizamos
			boolean resultado = clienteDao.actualizar(cliente);
			
			// Enviamos mensaje
			if (resultado) {
				session.setAttribute("mensaje", "Cliente actualizado exitosamente");
				session.setAttribute("tipoMensaje", "success");
			} else {
				session.setAttribute("mensaje", "Error al actualizar cliente");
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
			boolean resultado = clienteDao.eliminar(id);
			
			if (resultado) {
				session.setAttribute("mensaje", "Cliente eliminado exitosamente");
				session.setAttribute("tipoMensaje", "success");
			} else {
				session.setAttribute("mensaje", "Error al eliminar cliente");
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
		String numeroDocumento = req.getParameter("numeroDocumento");
		Cliente cliente = clienteDao.buscarPorDocumento(numeroDocumento);
		req.setAttribute("cliente", cliente);
		req.getRequestDispatcher("/WEB-INF/views/cliente/resultado-busqueda.jsp").forward(req, resp);
	}
}