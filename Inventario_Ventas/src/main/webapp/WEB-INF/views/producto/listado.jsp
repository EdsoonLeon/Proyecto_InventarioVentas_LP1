<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="layout" %>

<layout:layout title="Productos - Sistema de Inventario" pageTitle="Gestión de Productos">
    
    <!-- Mensajes -->
    <c:if test="${not empty sessionScope.mensaje}">
        <script>
            Swal.fire({
                icon: '${sessionScope.tipoMensaje}',
                title: '${sessionScope.tipoMensaje == "success" ? "Éxito" : "Error"}',
                text: '${sessionScope.mensaje}',
                background: '#3d5265',
                color: '#ecf0f1'
            });
        </script>
        <c:remove var="mensaje" scope="session"/>
        <c:remove var="tipoMensaje" scope="session"/>
    </c:if>
    
    <!-- Título y Botones -->
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2 style="color: var(--text-primary);">
            <i class="fas fa-boxes me-2" style="color: var(--primary-color);"></i> Lista de Productos
        </h2>
        <div>
            <a href="${pageContext.request.contextPath}/producto/stock-bajo" class="btn btn-warning me-2">
                <i class="fas fa-exclamation-triangle me-2"></i> Stock Bajo
            </a>
            <a href="${pageContext.request.contextPath}/producto/nuevo" class="btn btn-primary">
                <i class="fas fa-plus me-2"></i> Nuevo Producto
            </a>
        </div>
    </div>
    
    <!-- Card con la tabla -->
    <div class="card">
        <div class="card-header py-3">
            <h6 class="m-0 font-weight-bold">
                <i class="fas fa-table me-2"></i> Productos Registrados
            </h6>
        </div>
        <div class="card-body">
            <div class="table-responsive">
                <table class="table table-bordered table-hover" id="dataTable">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Código</th>
                            <th>Nombre</th>
                            <th>Categoría</th>
                            <th>Proveedor</th>
                            <th>Precio Compra</th>
                            <th>Precio Venta</th>
                            <th>Stock</th>
                            <th>Estado</th>
                            <th>Acciones</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="producto" items="${lstProducto}">
                            <tr>
                                <td>${producto.idProducto}</td>
                                <td><strong style="color: var(--primary-color);">${producto.codigo}</strong></td>
                                <td>${producto.nombre}</td>
                                <td>${producto.nombreCategoria}</td>
                                <td>${producto.nombreProveedor}</td>
                                <td>S/ ${producto.precioCompra}</td>
                                <td>S/ ${producto.precioVenta}</td>
                                <td>
                                    <c:choose>
                                        <c:when test="${producto.stockActual <= producto.stockMinimo}">
                                            <span class="badge bg-danger">${producto.stockActual}</span>
                                        </c:when>
                                        <c:when test="${producto.stockActual <= producto.stockMaximo * 0.3}">
                                            <span class="badge bg-warning">${producto.stockActual}</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="badge bg-success">${producto.stockActual}</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td>
                                    <c:choose>
                                        <c:when test="${producto.estado == 'activo'}">
                                            <span class="badge bg-success">Activo</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="badge bg-secondary">Inactivo</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td>
                                    <div class="btn-group" role="group">
                                        <a href="${pageContext.request.contextPath}/producto/edicion?id=${producto.idProducto}" 
                                           class="btn btn-sm btn-warning" 
                                           title="Editar">
                                            <i class="fas fa-edit"></i>
                                        </a>
                                        <button type="button" 
                                                class="btn btn-sm btn-danger" 
                                                onclick="confirmarEliminar(${producto.idProducto})"
                                                title="Eliminar">
                                            <i class="fas fa-trash"></i>
                                        </button>
                                    </div>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
    
    <script>
        $(document).ready(function() {
            $('#dataTable').DataTable({
                language: {
                    "sProcessing": "Procesando...",
                    "sLengthMenu": "Mostrar _MENU_ registros",
                    "sZeroRecords": "No se encontraron resultados",
                    "sEmptyTable": "Ningún dato disponible en esta tabla",
                    "sInfo": "Mostrando registros del _START_ al _END_ de un total de _TOTAL_ registros",
                    "sInfoEmpty": "Mostrando registros del 0 al 0 de un total de 0 registros",
                    "sInfoFiltered": "(filtrado de un total de _MAX_ registros)",
                    "sSearch": "Buscar:",
                    "oPaginate": {
                        "sFirst": "Primero",
                        "sLast": "Último",
                        "sNext": "Siguiente",
                        "sPrevious": "Anterior"
                    }
                },
                pageLength: 10,
                order: [[0, 'desc']]
            });
        });
        
        function confirmarEliminar(id) {
            Swal.fire({
                title: '¿Estás seguro?',
                text: "Esta acción eliminará el producto",
                icon: 'warning',
                showCancelButton: true,
                confirmButtonColor: '#e74c3c',
                cancelButtonColor: '#7f8c8d',
                confirmButtonText: 'Sí, eliminar',
                cancelButtonText: 'Cancelar',
                background: '#3d5265',
                color: '#ecf0f1'
            }).then((result) => {
                if (result.isConfirmed) {
                    window.location.href = '${pageContext.request.contextPath}/producto/eliminar?id=' + id;
                }
            });
        }
    </script>
    
</layout:layout>