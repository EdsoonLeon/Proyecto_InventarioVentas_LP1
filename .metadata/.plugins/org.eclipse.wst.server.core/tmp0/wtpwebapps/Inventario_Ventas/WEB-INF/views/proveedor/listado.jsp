<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="layout" %>

<layout:layout title="Proveedores - Sistema de Inventario" pageTitle="Gestión de Proveedores">
    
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
    
    <!-- Título y Botón Nuevo -->
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2 style="color: var(--text-primary);">
            <i class="fas fa-truck me-2" style="color: var(--primary-color);"></i> Lista de Proveedores
        </h2>
        <a href="${pageContext.request.contextPath}/proveedor/nuevo" class="btn btn-primary">
            <i class="fas fa-plus me-2"></i> Nuevo Proveedor
        </a>
    </div>
    
    <!-- Card con la tabla -->
    <div class="card">
        <div class="card-header py-3">
            <h6 class="m-0 font-weight-bold">
                <i class="fas fa-table me-2"></i> Proveedores Registrados
            </h6>
        </div>
        <div class="card-body">
            <div class="table-responsive">
                <table class="table table-bordered table-hover" id="dataTable">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Nombre</th>
                            <th>RUC</th>
                            <th>Teléfono</th>
                            <th>Email</th>
                            <th>Contacto</th>
                            <th>Estado</th>
                            <th>Acciones</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="proveedor" items="${lstProveedor}">
                            <tr>
                                <td>${proveedor.idProveedor}</td>
                                <td><strong style="color: var(--primary-color);">${proveedor.nombre}</strong></td>
                                <td>${proveedor.ruc}</td>
                                <td>${proveedor.telefono}</td>
                                <td>${proveedor.email}</td>
                                <td>
                                    ${proveedor.contactoNombre}<br>
                                    <small class="text-muted">${proveedor.contactoTelefono}</small>
                                </td>
                                <td>
                                    <c:choose>
                                        <c:when test="${proveedor.estado == 'activo'}">
                                            <span class="badge bg-success">Activo</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="badge bg-secondary">Inactivo</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td>
                                    <div class="btn-group" role="group">
                                        <a href="${pageContext.request.contextPath}/proveedor/edicion?id=${proveedor.idProveedor}" 
                                           class="btn btn-sm btn-warning" 
                                           title="Editar">
                                            <i class="fas fa-edit"></i>
                                        </a>
                                        <button type="button" 
                                                class="btn btn-sm btn-danger" 
                                                onclick="confirmarEliminar(${proveedor.idProveedor})"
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
                text: "Esta acción eliminará el proveedor",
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
                    window.location.href = '${pageContext.request.contextPath}/proveedor/eliminar?id=' + id;
                }
            });
        }
    </script>
    
</layout:layout>