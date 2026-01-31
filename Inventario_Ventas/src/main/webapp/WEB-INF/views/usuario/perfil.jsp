<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="layout" %>

<layout:layout title="Mi Perfil - Sistema de Inventario" pageTitle="Mi Perfil">
    
    <div class="row">
        <!-- Información del Usuario -->
        <div class="col-lg-4">
            <div class="card mb-4">
                <div class="card-body text-center">
                    <div class="mb-3">
                        <div class="rounded-circle bg-primary d-inline-flex align-items-center justify-content-center" 
                             style="width: 120px; height: 120px;">
                            <h1 class="text-white mb-0">
                                ${usuario.nombres.substring(0,1)}${usuario.apellidos.substring(0,1)}
                            </h1>
                        </div>
                    </div>
                    <h5 class="mb-1">${usuario.nombres} ${usuario.apellidos}</h5>
                    <p class="text-muted mb-1">@${usuario.username}</p>
                    <p class="text-muted mb-3">${usuario.nombreRol}</p>
                    <span class="badge ${usuario.estado == 'activo' ? 'bg-success' : 'bg-secondary'}">
                        ${usuario.estado}
                    </span>
                </div>
            </div>
            
            <!-- Estadísticas -->
            <div class="card">
                <div class="card-header py-3">
                    <h6 class="m-0 font-weight-bold">
                        <i class="fas fa-chart-bar me-2"></i> Estadísticas
                    </h6>
                </div>
                <div class="card-body">
                    <div class="mb-3">
                        <small class="text-muted">Último acceso:</small>
                        <p class="mb-0"><strong>${usuario.ultimoAcceso}</strong></p>
                    </div>
                    <div class="mb-3">
                        <small class="text-muted">Fecha de registro:</small>
                        <p class="mb-0"><strong>${usuario.fechaCreacion}</strong></p>
                    </div>
                    <div class="mb-0">
                        <small class="text-muted">Intentos fallidos:</small>
                        <p class="mb-0"><strong>${usuario.intentosFallidos}</strong></p>
                    </div>
                </div>
            </div>
        </div>
        
        <!-- Detalles del Perfil -->
        <div class="col-lg-8">
            <div class="card mb-4">
                <div class="card-header py-3">
                    <h6 class="m-0 font-weight-bold">
                        <i class="fas fa-user me-2"></i> Información Personal
                    </h6>
                </div>
                <div class="card-body">
                    <div class="row mb-3">
                        <div class="col-sm-3">
                            <p class="mb-0 fw-bold">Username:</p>
                        </div>
                        <div class="col-sm-9">
                            <p class="text-muted mb-0">${usuario.username}</p>
                        </div>
                    </div>
                    <hr>
                    <div class="row mb-3">
                        <div class="col-sm-3">
                            <p class="mb-0 fw-bold">Nombres:</p>
                        </div>
                        <div class="col-sm-9">
                            <p class="text-muted mb-0">${usuario.nombres}</p>
                        </div>
                    </div>
                    <hr>
                    <div class="row mb-3">
                        <div class="col-sm-3">
                            <p class="mb-0 fw-bold">Apellidos:</p>
                        </div>
                        <div class="col-sm-9">
                            <p class="text-muted mb-0">${usuario.apellidos}</p>
                        </div>
                    </div>
                    <hr>
                    <div class="row mb-3">
                        <div class="col-sm-3">
                            <p class="mb-0 fw-bold">Email:</p>
                        </div>
                        <div class="col-sm-9">
                            <p class="text-muted mb-0">${usuario.email}</p>
                        </div>
                    </div>
                    <hr>
                    <div class="row mb-3">
                        <div class="col-sm-3">
                            <p class="mb-0 fw-bold">Rol:</p>
                        </div>
                        <div class="col-sm-9">
                            <p class="text-muted mb-0">${usuario.nombreRol}</p>
                        </div>
                    </div>
                    <hr>
                    <div class="row">
                        <div class="col-sm-3">
                            <p class="mb-0 fw-bold">ID Usuario:</p>
                        </div>
                        <div class="col-sm-9">
                            <p class="text-muted mb-0">${usuario.idUsuario}</p>
                        </div>
                    </div>
                </div>
            </div>
            
            <!-- Permisos del Usuario -->
            <div class="card">
                <div class="card-header py-3">
                    <h6 class="m-0 font-weight-bold">
                        <i class="fas fa-shield-alt me-2"></i> Permisos Asignados
                    </h6>
                </div>
                <div class="card-body">
                    <c:choose>
                        <c:when test="${not empty permisos}">
                            <div class="table-responsive">
                                <table class="table table-sm table-hover">
                                    <thead>
                                        <tr>
                                            <th>Módulo</th>
                                            <th>Acción</th>
                                            <th>Descripción</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <c:forEach var="permiso" items="${permisos}">
                                            <tr>
                                                <td><span class="badge bg-primary">${permiso.modulo}</span></td>
                                                <td><strong>${permiso.accion}</strong></td>
                                                <td>${permiso.descripcion}</td>
                                            </tr>
                                        </c:forEach>
                                    </tbody>
                                </table>
                            </div>
                        </c:when>
                        <c:otherwise>
                            <p class="text-center text-muted mb-0">No hay permisos asignados</p>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
        </div>
    </div>
    
    <!-- Botón para volver -->
    <div class="mt-4">
        <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-secondary">
            <i class="fas fa-arrow-left me-2"></i> Regresar
        </a>
    </div>
    
</layout:layout>