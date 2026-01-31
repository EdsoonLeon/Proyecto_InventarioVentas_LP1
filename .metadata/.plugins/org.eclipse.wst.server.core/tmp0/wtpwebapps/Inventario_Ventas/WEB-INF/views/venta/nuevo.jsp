<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="layout"%>

<layout:layout title="Nueva Venta - Sistema de Inventario"
	pageTitle="Nueva Venta">

	<div class="row">
		<!-- Columna Principal -->
		<div class="col-lg-8">
			<!-- Productos Disponibles -->
			<div class="card mb-3">
				<div class="card-header py-3">
					<h6 class="m-0 font-weight-bold">
						<i class="fas fa-box me-2"></i> Productos Disponibles
					</h6>
				</div>
				<div class="card-body">
					<div class="mb-3">
						<input type="text" class="form-control" id="buscarProducto"
							placeholder="Buscar producto por código o nombre...">
					</div>

					<div class="table-responsive"
						style="max-height: 400px; overflow-y: auto;">
						<table class="table table-sm table-hover" id="tablaProductos">
							<thead class="sticky-top"
								style="background-color: #4a6179; color: #ecf0f1;">
								<tr>
									<th>Código</th>
									<th>Producto</th>
									<th>Stock</th>
									<th>Precio</th>
									<th>Acción</th>
								</tr>
							</thead>
							<tbody>
								<c:forEach var="producto" items="${lstProducto}">
									<tr class="producto-row" data-id="${producto.idProducto}"
										data-codigo="${producto.codigo}"
										data-nombre="${producto.nombre}"
										data-precio="${producto.precioVenta}"
										data-stock="${producto.stockActual}">
										<td>${producto.codigo}</td>
										<td>${producto.nombre}</td>
										<td><span
											class="badge ${producto.stockActual > 0 ? 'bg-success' : 'bg-danger'}">
												${producto.stockActual} </span></td>
										<td>S/ ${producto.precioVenta}</td>
										<td>
											<button type="button"
												class="btn btn-sm btn-primary agregar-btn"
												data-id="${producto.idProducto}"
												data-codigo="${producto.codigo}"
												data-nombre="${producto.nombre}"
												data-precio="${producto.precioVenta}"
												data-stock="${producto.stockActual}"
												${producto.stockActual <= 0 ? 'disabled' : ''}>
												<i class="fas fa-plus"></i>
											</button>
										</td>
									</tr>
								</c:forEach>
							</tbody>
						</table>
					</div>
				</div>
			</div>
		</div>

		<!-- Columna del Carrito -->
		<div class="col-lg-4">
			<!-- Información del Cliente -->
			<div class="card mb-3">
				<div class="card-header py-2">
					<h6 class="m-0 font-weight-bold">
						<i class="fas fa-user me-2"></i> Cliente
					</h6>
				</div>
				<div class="card-body">
					<select class="form-select form-select-sm" id="idCliente" required>
						<option value="">Seleccione un cliente</option>
						<c:forEach var="cliente" items="${lstCliente}">
							<option value="${cliente.idCliente}">${cliente.nombres}
								${cliente.apellidos} - ${cliente.numeroDocumento}</option>
						</c:forEach>
					</select>
				</div>
			</div>

			<!-- Carrito de Compra -->
			<div class="card mb-3">
				<div class="card-header py-2">
					<h6 class="m-0 font-weight-bold">
						<i class="fas fa-shopping-cart me-2"></i> Carrito <span
							class="badge bg-primary" id="contadorCarrito">0</span>
					</h6>
				</div>
				<div class="card-body p-2">
					<div id="carritoItems" style="max-height: 300px; overflow-y: auto;">
						<p class="text-center text-muted">El carrito está vacío</p>
					</div>
				</div>
			</div>

			<!-- Totales -->
			<div class="card mb-3">
				<div class="card-body">
					<div class="d-flex justify-content-between mb-2">
						<span>Subtotal:</span> <strong id="subtotalVenta">S/ 0.00</strong>
					</div>
					<div class="d-flex justify-content-between mb-2">
						<span>IGV (18%):</span> <strong id="igvVenta">S/ 0.00</strong>
					</div>
					<div class="d-flex justify-content-between mb-2">
						<span>Descuento:</span> <input type="number"
							class="form-control form-control-sm" id="descuentoVenta"
							value="0" step="0.01" style="width: 100px; display: inline;"
							onchange="calcularTotales()">
					</div>
					<hr>
					<div class="d-flex justify-content-between">
						<h5>TOTAL:</h5>
						<h5 style="color: var(--primary-color);" id="totalVenta">S/
							0.00</h5>
					</div>
				</div>
			</div>

			<!-- Comprobante y Pago -->
			<div class="card mb-3">
				<div class="card-body">
					<div class="mb-2">
						<label class="form-label">Tipo Comprobante</label> <select
							class="form-select form-select-sm" id="tipoComprobante">
							<option value="Boleta">Boleta</option>
							<option value="Factura">Factura</option>
							<option value="Ticket">Ticket</option>
						</select>
					</div>

					<div class="row mb-2">
						<div class="col-6">
							<label class="form-label">Serie</label> <input type="text"
								class="form-control form-control-sm" id="serieComprobante"
								value="B001" maxlength="4">
						</div>
						<div class="col-6">
							<label class="form-label">Número</label> <input type="text"
								class="form-control form-control-sm" id="numeroComprobante"
								placeholder="0000001" maxlength="8">
						</div>
					</div>

					<div class="mb-2">
						<label class="form-label">Método de Pago</label> <select
							class="form-select form-select-sm" id="metodoPago">
							<option value="efectivo">Efectivo</option>
							<option value="tarjeta">Tarjeta</option>
							<option value="transferencia">Transferencia</option>
							<option value="yape">Yape</option>
							<option value="plin">Plin</option>
						</select>
					</div>

					<div class="mb-2">
						<label class="form-label">Observaciones</label>
						<textarea class="form-control form-control-sm" id="observaciones"
							rows="2"></textarea>
					</div>
				</div>
			</div>

			<!-- Botones de Acción -->
			<div class="d-grid gap-2">
				<button type="button" class="btn btn-success"
					onclick="procesarVenta()">
					<i class="fas fa-check me-2"></i> Procesar Venta
				</button>
				<a href="${pageContext.request.contextPath}/venta/listado"
					class="btn btn-secondary"> <i class="fas fa-times me-2"></i>
					Cancelar
				</a>
			</div>
		</div>
	</div>

	<script>
        // Variables globales
        let carrito = [];
        
        // Agregar evento a todos los botones de agregar
        document.addEventListener('DOMContentLoaded', function() {
            document.querySelectorAll('.agregar-btn').forEach(btn => {
                btn.addEventListener('click', function() {
                    const id = parseInt(this.dataset.id);
                    const codigo = this.dataset.codigo;
                    const nombre = this.dataset.nombre;
                    const precio = parseFloat(this.dataset.precio);
                    const stock = parseInt(this.dataset.stock);
                    
                    agregarAlCarrito(id, codigo, nombre, precio, stock);
                });
            });
        });
        
        // Función para agregar producto al carrito
        function agregarAlCarrito(id, codigo, nombre, precio, stockDisponible) {
            console.log('Agregando:', {id, codigo, nombre, precio, stockDisponible}); // Para debug
            
            let index = carrito.findIndex(item => item.id === id);
            
            if (index !== -1) {
                if (carrito[index].cantidad < stockDisponible) {
                    carrito[index].cantidad++;
                    actualizarCarrito();
                } else {
                    Swal.fire({
                        icon: 'warning',
                        title: 'Stock insuficiente',
                        text: 'No hay más unidades disponibles',
                        background: '#3d5265',
                        color: '#ecf0f1'
                    });
                }
            } else {
                carrito.push({
                    id: id,
                    codigo: codigo,
                    nombre: nombre,
                    precio: precio,
                    cantidad: 1,
                    stockDisponible: stockDisponible,
                    descuento: 0
                });
                actualizarCarrito();
            }
        }
        
        // Función para actualizar la vista del carrito
        function actualizarCarrito() {
            let html = '';
            
            if (carrito.length === 0) {
                html = '<p class="text-center text-muted">El carrito está vacío</p>';
            } else {
                carrito.forEach((item, index) => {
                    let subtotalItem = (item.cantidad * item.precio) - item.descuento;
                    html += `
                        <div class="card mb-2">
                            <div class="card-body p-2">
                                <div class="d-flex justify-content-between align-items-start mb-1">
                                    <small><strong>\${item.nombre}</strong></small>
                                    <button class="btn btn-danger btn-sm" onclick="eliminarDelCarrito(\${index})" style="padding: 2px 6px;">
                                        <i class="fas fa-times"></i>
                                    </button>
                                </div>
                                <small class="text-muted">Código: \${item.codigo}</small><br>
                                <small class="text-muted">Precio: S/ \${item.precio.toFixed(2)}</small>
                                <div class="input-group input-group-sm mt-1">
                                    <button class="btn btn-outline-secondary" type="button" onclick="cambiarCantidad(\${index}, -1)">-</button>
                                    <input type="number" class="form-control text-center" value="\${item.cantidad}" 
                                           min="1" max="\${item.stockDisponible}" 
                                           onchange="actualizarCantidad(\${index}, this.value)" style="max-width: 60px;">
                                    <button class="btn btn-outline-secondary" type="button" onclick="cambiarCantidad(\${index}, 1)">+</button>
                                </div>
                                <div class="d-flex justify-content-between mt-1">
                                    <small>Subtotal:</small>
                                    <strong>S/ \${subtotalItem.toFixed(2)}</strong>
                                </div>
                            </div>
                        </div>
                    `;
                });
            }
            
            document.getElementById('carritoItems').innerHTML = html;
            document.getElementById('contadorCarrito').textContent = carrito.length;
            calcularTotales();
        }
        
        // Función para cambiar cantidad
        function cambiarCantidad(index, cambio) {
            let nuevaCantidad = carrito[index].cantidad + cambio;
            if (nuevaCantidad >= 1 && nuevaCantidad <= carrito[index].stockDisponible) {
                carrito[index].cantidad = nuevaCantidad;
                actualizarCarrito();
            }
        }
        
        // Función para actualizar cantidad manualmente
        function actualizarCantidad(index, cantidad) {
            cantidad = parseInt(cantidad);
            if (cantidad >= 1 && cantidad <= carrito[index].stockDisponible) {
                carrito[index].cantidad = cantidad;
                actualizarCarrito();
            } else {
                actualizarCarrito();
            }
        }
        
        // Función para eliminar del carrito
        function eliminarDelCarrito(index) {
            carrito.splice(index, 1);
            actualizarCarrito();
        }
        
        // Función para calcular totales
        function calcularTotales() {
            let subtotal = 0;
            carrito.forEach(item => {
                subtotal += (item.cantidad * item.precio) - item.descuento;
            });
            
            let igv = subtotal * 0.18;
            let descuento = parseFloat(document.getElementById('descuentoVenta').value) || 0;
            let total = subtotal + igv - descuento;
            
            document.getElementById('subtotalVenta').textContent = 'S/ ' + subtotal.toFixed(2);
            document.getElementById('igvVenta').textContent = 'S/ ' + igv.toFixed(2);
            document.getElementById('totalVenta').textContent = 'S/ ' + total.toFixed(2);
        }
        
        // Función para procesar la venta
        function procesarVenta() {
            if (carrito.length === 0) {
                Swal.fire({
                    icon: 'warning',
                    title: 'Carrito vacío',
                    text: 'Debe agregar al menos un producto',
                    background: '#3d5265',
                    color: '#ecf0f1'
                });
                return;
            }
            
            let idCliente = document.getElementById('idCliente').value;
            if (!idCliente) {
                Swal.fire({
                    icon: 'warning',
                    title: 'Cliente requerido',
                    text: 'Debe seleccionar un cliente',
                    background: '#3d5265',
                    color: '#ecf0f1'
                });
                return;
            }
            
            let numeroComprobante = document.getElementById('numeroComprobante').value;
            if (!numeroComprobante) {
                Swal.fire({
                    icon: 'warning',
                    title: 'Comprobante requerido',
                    text: 'Debe ingresar el número de comprobante',
                    background: '#3d5265',
                    color: '#ecf0f1'
                });
                return;
            }
            
            let form = document.createElement('form');
            form.method = 'POST';
            form.action = '${pageContext.request.contextPath}/venta/registrar';
            
            form.appendChild(crearInput('idCliente', idCliente));
            form.appendChild(crearInput('tipoComprobante', document.getElementById('tipoComprobante').value));
            form.appendChild(crearInput('serieComprobante', document.getElementById('serieComprobante').value));
            form.appendChild(crearInput('numeroComprobante', numeroComprobante));
            form.appendChild(crearInput('subtotal', document.getElementById('subtotalVenta').textContent.replace('S/ ', '')));
            form.appendChild(crearInput('igv', document.getElementById('igvVenta').textContent.replace('S/ ', '')));
            form.appendChild(crearInput('descuento', document.getElementById('descuentoVenta').value));
            form.appendChild(crearInput('total', document.getElementById('totalVenta').textContent.replace('S/ ', '')));
            form.appendChild(crearInput('metodoPago', document.getElementById('metodoPago').value));
            form.appendChild(crearInput('observaciones', document.getElementById('observaciones').value));
            
            carrito.forEach(item => {
                form.appendChild(crearInput('productoId[]', item.id));
                form.appendChild(crearInput('cantidad[]', item.cantidad));
                form.appendChild(crearInput('precioUnitario[]', item.precio));
                form.appendChild(crearInput('descuentoDetalle[]', item.descuento));
            });
            
            document.body.appendChild(form);
            form.submit();
        }
        
        function crearInput(name, value) {
            let input = document.createElement('input');
            input.type = 'hidden';
            input.name = name;
            input.value = value;
            return input;
        }
        
        // Búsqueda de productos
        document.getElementById('buscarProducto').addEventListener('keyup', function() {
            let filtro = this.value.toLowerCase();
            document.querySelectorAll('.producto-row').forEach(fila => {
                let codigo = fila.dataset.codigo.toLowerCase();
                let nombre = fila.dataset.nombre.toLowerCase();
                
                if (codigo.includes(filtro) || nombre.includes(filtro)) {
                    fila.style.display = '';
                } else {
                    fila.style.display = 'none';
                }
            });
        });
    </script>

</layout:layout>