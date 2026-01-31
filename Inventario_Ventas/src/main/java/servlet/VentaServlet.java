package servlet;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import dao.VentaDao;
import dao.ClienteDao;
import dao.ProductoDao;
import factory.DaoFactory;
import model.Venta;
import model.DetalleVenta;
import model.Usuario;

@WebServlet("/venta/*")
public class VentaServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private VentaDao ventaDao;
	private ClienteDao clienteDao;
	private ProductoDao productoDao;
	
	public void init(ServletConfig config) throws ServletException {
		DaoFactory daoFactory = DaoFactory.getDaoFactory(DaoFactory.MYSQL);
		ventaDao = daoFactory.getVentaDao();
		clienteDao = daoFactory.getClienteDao();
		productoDao = daoFactory.getProductoDao();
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
			session.setAttribute("mensaje", "Acceso denegado. No tiene permisos para gestionar ventas.");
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
				case "/detalle":
					detalle(request, response);
					break;
				case "/anular":
					anular(request, response);
					break;
				case "/reporte":
					reporte(request, response);
					break;
				default:
					request.getRequestDispatcher("/WEB-INF/views/error404.jsp").forward(request, response);
			}
		}
	}
	
	private void listado(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		req.setAttribute("lstVenta", ventaDao.listar());
		req.getRequestDispatcher("/WEB-INF/views/venta/listado.jsp").forward(req, resp);
	}
	
	private void nuevo(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		req.setAttribute("lstCliente", clienteDao.listar());
		req.setAttribute("lstProducto", productoDao.listar());
		req.getRequestDispatcher("/WEB-INF/views/venta/nuevo.jsp").forward(req, resp);
	}
	
	private void registrar(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		HttpSession session = req.getSession();
		
		try {
			// Obtener usuario de la sesión
			Usuario usuario = (Usuario) session.getAttribute("usuario");
			if (usuario == null) {
				resp.sendRedirect(req.getContextPath() + "/login");
				return;
			}
			
			// Datos de la venta
			Integer idCliente = Integer.parseInt(req.getParameter("idCliente"));
			String tipoComprobante = req.getParameter("tipoComprobante");
			String serieComprobante = req.getParameter("serieComprobante");
			String numeroComprobante = req.getParameter("numeroComprobante");
			Double subtotal = Double.parseDouble(req.getParameter("subtotal"));
			Double igv = Double.parseDouble(req.getParameter("igv"));
			Double descuento = Double.parseDouble(req.getParameter("descuento"));
			Double total = Double.parseDouble(req.getParameter("total"));
			String metodoPago = req.getParameter("metodoPago");
			String observaciones = req.getParameter("observaciones");
			
			// Crear venta
			Venta venta = new Venta();
			venta.setIdCliente(idCliente);
			venta.setIdUsuario(usuario.getIdUsuario());
			venta.setTipoComprobante(tipoComprobante);
			venta.setSerieComprobante(serieComprobante);
			venta.setNumeroComprobante(numeroComprobante);
			venta.setSubtotal(subtotal);
			venta.setIgv(igv);
			venta.setDescuento(descuento);
			venta.setTotal(total);
			venta.setMetodoPago(metodoPago);
			venta.setObservaciones(observaciones);
			venta.setEstado("completada");
			
			// Obtener detalles de la venta (del formulario)
			String[] productosId = req.getParameterValues("productoId[]");
			String[] cantidades = req.getParameterValues("cantidad[]");
			String[] preciosUnitarios = req.getParameterValues("precioUnitario[]");
			String[] descuentosDetalle = req.getParameterValues("descuentoDetalle[]");
			
			List<DetalleVenta> detalles = new ArrayList<>();
			
			if (productosId != null) {
				for (int i = 0; i < productosId.length; i++) {
					DetalleVenta detalle = new DetalleVenta();
					detalle.setIdProducto(Integer.parseInt(productosId[i]));
					detalle.setCantidad(Integer.parseInt(cantidades[i]));
					detalle.setPrecioUnitario(Double.parseDouble(preciosUnitarios[i]));
					detalle.setDescuento(Double.parseDouble(descuentosDetalle[i]));
					detalles.add(detalle);
				}
			}
			
			venta.setDetalles(detalles);
			
			// Insertar venta
			boolean resultado = ventaDao.insertar(venta);
			
			if (resultado) {
				session.setAttribute("mensaje", "Venta registrada exitosamente");
				session.setAttribute("tipoMensaje", "success");
			} else {
				session.setAttribute("mensaje", "Error al registrar venta");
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
	
	private void detalle(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		Integer id = Integer.parseInt(req.getParameter("id"));
		Venta venta = ventaDao.obtener(id);
		req.setAttribute("venta", venta);
		req.getRequestDispatcher("/WEB-INF/views/venta/detalle.jsp").forward(req, resp);
	}
	
	private void anular(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		var session = req.getSession();
		
		try {
			Integer id = Integer.parseInt(req.getParameter("id"));
			boolean resultado = ventaDao.anular(id);
			
			if (resultado) {
				session.setAttribute("mensaje", "Venta anulada exitosamente");
				session.setAttribute("tipoMensaje", "success");
			} else {
				session.setAttribute("mensaje", "Error al anular venta");
				session.setAttribute("tipoMensaje", "error");
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			session.setAttribute("mensaje", "Error: " + e.getMessage());
			session.setAttribute("tipoMensaje", "error");
		}
		
		resp.sendRedirect(req.getContextPath() + req.getServletPath() + "/listado");
	}
	
	private void reporte(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		try {
			String fechaInicioStr = req.getParameter("fechaInicio");
			String fechaFinStr = req.getParameter("fechaFin");
			
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			Date fechaInicio = sdf.parse(fechaInicioStr);
			Date fechaFin = sdf.parse(fechaFinStr);
			
			List<Venta> ventas = ventaDao.porFecha(fechaInicio, fechaFin);
			
			req.setAttribute("lstVenta", ventas);
			req.setAttribute("fechaInicio", fechaInicioStr);
			req.setAttribute("fechaFin", fechaFinStr);
			req.getRequestDispatcher("/WEB-INF/views/venta/reporte.jsp").forward(req, resp);
			
		} catch (Exception e) {
			e.printStackTrace();
			req.getRequestDispatcher("/WEB-INF/views/error404.jsp").forward(req, resp);
		}
	}
}