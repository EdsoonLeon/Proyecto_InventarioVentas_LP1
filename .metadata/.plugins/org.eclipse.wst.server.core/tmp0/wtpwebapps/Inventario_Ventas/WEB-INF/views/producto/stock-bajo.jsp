<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="layout" %>

<layout:layout title="Stock Bajo - Sistema de Inventario" pageTitle="Productos con Stock Bajo">
    
    <!-- Título y Botón Volver -->
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2 style="color: var(--text-primary);">
            <i class="fas fa-exclamation-triangle me-2" style="color: #f39c12;"></i> Productos con Stock Bajo
        </h2>
        <a href="${pageContext.request.contextPath}/producto/listado" class="btn btn-secondary">
            <i class="fas fa-arrow-left me-2"></i> Volver
        </a>
    </div>
    
    <!-- Card con la tabla -->
    <div class="card border-warning">
        <div class="card-header py-3 bg-warning">
            <h6 class="m-0 font-weight-bold text-dark">
                <i class="fas fa-table me-2"></i> Productos que Requieren Reabastecimiento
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
                            <th>Stock Actual</th>
                            <th>Stock Mínimo</th>
                            <th>Diferencia</th>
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
                                <td><span class="badge bg-danger">${producto.stockActual}</span></td>
                                <td><span class="badge bg-warning">${producto.stockMinimo}</span></td>
                                <td><strong style="color: #e74c3c;">${producto.stockMinimo - producto.stockActual}</strong></td>
                                <td>
                                    <a href="${pageContext.request.contextPath}/producto/edicion?id=${producto.idProducto}" 
                                       class="btn btn-sm btn-warning" 
                                       title="Editar">
                                        <i class="fas fa-edit"></i> Actualizar Stock
                                    </a>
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
                    "sZeroRecords": "No se encontraron productos con stock bajo",
                    "sEmptyTable": "No hay productos con stock bajo",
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
                order: [[7, 'desc']] // Ordenar por diferencia descendente
            });
        });
    </script>
    
</layout:layout>