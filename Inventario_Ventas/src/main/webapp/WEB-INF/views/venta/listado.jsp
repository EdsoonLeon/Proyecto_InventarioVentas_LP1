<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="layout" %>

<layout:layout title="Ventas - Sistema de Inventario" pageTitle="Gestión de Ventas">
    
    <!-- ========== MENSAJE DE CONFIRMACIÓN ========== -->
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
    <!-- ============================================== -->
    
    <!-- Título y Botón Nuevo -->
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2 style="color: var(--text-primary);">
            <i class="fas fa-shopping-cart me-2" style="color: var(--primary-color);"></i> Lista de Ventas
        </h2>
        <a href="${pageContext.request.contextPath}/venta/nuevo" class="btn btn-primary">
            <i class="fas fa-plus me-2"></i> Nueva Venta
        </a>
    </div>
    
    <!-- Card con la tabla -->
    <div class="card">
        <div class="card-header py-3">
            <h6 class="m-0 font-weight-bold">
                <i class="fas fa-table me-2"></i> Ventas Registradas
            </h6>
        </div>
        <div class="card-body">
            <div class="table-responsive">
                <table class="table table-bordered table-hover" id="dataTable">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>N° Venta</th>
                            <th>Cliente</th>
                            <th>Fecha</th>
                            <th>Comprobante</th>
                            <th>Método Pago</th>
                            <th>Total</th>
                            <th>Estado</th>
                            <th>Acciones</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="venta" items="${lstVenta}">
                            <tr>
                                <td>${venta.idVenta}</td>
                                <td><strong style="color: var(--primary-color);">${venta.numeroVenta}</strong></td>
                                <td>
                                    ${venta.nombreCliente}<br>
                                    <small class="text-muted">${venta.documentoCliente}</small>
                                </td>
                                <td>${venta.fechaVenta}</td>
                                <td>
                                    ${venta.tipoComprobante}<br>
                                    <small>${venta.serieComprobante}-${venta.numeroComprobante}</small>
                                </td>
                                <td>
                                    <c:choose>
                                        <c:when test="${venta.metodoPago == 'efectivo'}">
                                            <span class="badge bg-success">Efectivo</span>
                                        </c:when>
                                        <c:when test="${venta.metodoPago == 'tarjeta'}">
                                            <span class="badge bg-info">Tarjeta</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="badge bg-primary">${venta.metodoPago}</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td><strong>S/ ${venta.total}</strong></td>
                                <td>
                                    <c:choose>
                                        <c:when test="${venta.estado == 'completada'}">
                                            <span class="badge bg-success">Completado</span>
                                        </c:when>
                                        <c:when test="${venta.estado == 'anulada'}">
                                            <span class="badge bg-danger">Anulada</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="badge bg-warning">Pendiente</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td>
                                    <div class="btn-group" role="group">
                                        <a href="${pageContext.request.contextPath}/venta/detalle?id=${venta.idVenta}" 
                                           class="btn btn-sm btn-info" 
                                           title="Ver Detalle">
                                            <i class="fas fa-eye"></i>
                                        </a>
                                        <c:if test="${venta.estado == 'completada'}">
                                            <button type="button" 
                                                    class="btn btn-sm btn-danger" 
                                                    onclick="confirmarAnular(${venta.idVenta})"
                                                    title="Anular Venta">
                                                <i class="fas fa-ban"></i>
                                            </button>
                                        </c:if>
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
        
        function confirmarAnular(id) {
            Swal.fire({
                title: '¿Anular esta venta?',
                text: "Esta acción devolverá el stock de los productos",
                icon: 'warning',
                showCancelButton: true,
                confirmButtonColor: '#e74c3c',
                cancelButtonColor: '#7f8c8d',
                confirmButtonText: 'Sí, anular',
                cancelButtonText: 'Cancelar',
                background: '#3d5265',
                color: '#ecf0f1'
            }).then((result) => {
                if (result.isConfirmed) {
                    window.location.href = '${pageContext.request.contextPath}/venta/anular?id=' + id;
                }
            });
        }
    </script>
    
</layout:layout>