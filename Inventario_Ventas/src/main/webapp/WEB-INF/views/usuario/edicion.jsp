<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="layout" %>

<layout:layout title="Editar Usuario - Sistema de Inventario" pageTitle="Editar Usuario">
    
    <div class="row justify-content-center">
        <div class="col-lg-8">
            <div class="card">
                <div class="card-header py-3">
                    <h6 class="m-0 font-weight-bold">
                        <i class="fas fa-user-edit me-2"></i> Editar Usuario
                    </h6>
                </div>
                <div class="card-body">
                    <form action="${pageContext.request.contextPath}/usuario/actualizar" method="post" id="formUsuario">
                        <input type="hidden" name="id" value="${usuario.idUsuario}">
                        
                        <!-- Username -->
                        <div class="mb-3">
                            <label for="username" class="form-label">Username *</label>
                            <input type="text" class="form-control" id="username" name="username" required
                                   value="${usuario.username}">
                        </div>
                        
                        <div class="row">
                            <!-- Nombres -->
                            <div class="col-md-6 mb-3">
                                <label for="nombres" class="form-label">Nombres *</label>
                                <input type="text" class="form-control" id="nombres" name="nombres" required
                                       value="${usuario.nombres}">
                            </div>
                            
                            <!-- Apellidos -->
                            <div class="col-md-6 mb-3">
                                <label for="apellidos" class="form-label">Apellidos *</label>
                                <input type="text" class="form-control" id="apellidos" name="apellidos" required
                                       value="${usuario.apellidos}">
                            </div>
                        </div>
                        
                        <!-- Email -->
                        <div class="mb-3">
                            <label for="email" class="form-label">Email *</label>
                            <input type="email" class="form-control" id="email" name="email" required
                                   value="${usuario.email}">
                        </div>
                        
                        <!-- Rol -->
                        <div class="mb-3">
                            <label for="idRol" class="form-label">Rol *</label>
                            <select class="form-select" id="idRol" name="idRol" required>
                                <option value="">Seleccione un rol</option>
                                <option value="1" ${usuario.idRol == 1 ? 'selected' : ''}>Administrador</option>
                                <option value="2" ${usuario.idRol == 2 ? 'selected' : ''}>Vendedor</option>
                                <option value="3" ${usuario.idRol == 3 ? 'selected' : ''}>Almacenero</option>
                            </select>
                        </div>
                        
                        <hr class="my-4">
                        
                        <!-- Botones -->
                        <div class="d-flex justify-content-between">
                            <a href="${pageContext.request.contextPath}/usuario/listado" class="btn btn-secondary">
                                <i class="fas fa-times me-2"></i> Cancelar
                            </a>
                            <button type="submit" class="btn btn-primary">
                                <i class="fas fa-save me-2"></i> Actualizar
                            </button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
    
</layout:layout>