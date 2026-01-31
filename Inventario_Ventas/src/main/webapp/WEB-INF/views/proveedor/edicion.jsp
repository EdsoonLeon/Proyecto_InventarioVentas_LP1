<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="layout" %>

<layout:layout title="Editar Proveedor - Sistema de Inventario" pageTitle="Editar Proveedor">
    
    <div class="row justify-content-center">
        <div class="col-lg-10">
            <div class="card">
                <div class="card-header py-3">
                    <h6 class="m-0 font-weight-bold">
                        <i class="fas fa-edit me-2"></i> Editar Proveedor
                    </h6>
                </div>
                <div class="card-body">
                    <form action="${pageContext.request.contextPath}/proveedor/actualizar" method="post" id="formProveedor">
                        <input type="hidden" name="id" value="${proveedor.idProveedor}">
                        
                        <div class="row">
                            <!-- Nombre -->
                            <div class="col-md-6 mb-3">
                                <label for="nombre" class="form-label">Nombre *</label>
                                <input type="text" class="form-control" id="nombre" name="nombre" required
                                       value="${proveedor.nombre}">
                            </div>
                            
                            <!-- RUC -->
                            <div class="col-md-6 mb-3">
                                <label for="ruc" class="form-label">RUC *</label>
                                <input type="text" class="form-control" id="ruc" name="ruc" required
                                       value="${proveedor.ruc}" maxlength="11">
                            </div>
                        </div>
                        
                        <!-- Dirección -->
                        <div class="mb-3">
                            <label for="direccion" class="form-label">Dirección</label>
                            <textarea class="form-control" id="direccion" name="direccion" rows="2">${proveedor.direccion}</textarea>
                        </div>
                        
                        <div class="row">
                            <!-- Teléfono -->
                            <div class="col-md-6 mb-3">
                                <label for="telefono" class="form-label">Teléfono</label>
                                <input type="text" class="form-control" id="telefono" name="telefono"
                                       value="${proveedor.telefono}">
                            </div>
                            
                            <!-- Email -->
                            <div class="col-md-6 mb-3">
                                <label for="email" class="form-label">Email</label>
                                <input type="email" class="form-control" id="email" name="email"
                                       value="${proveedor.email}">
                            </div>
                        </div>
                        
                        <h6 class="mt-4 mb-3" style="color: var(--primary-color);">
                            <i class="fas fa-user me-2"></i> Información de Contacto
                        </h6>
                        
                        <div class="row">
                            <!-- Contacto Nombre -->
                            <div class="col-md-6 mb-3">
                                <label for="contactoNombre" class="form-label">Nombre del Contacto</label>
                                <input type="text" class="form-control" id="contactoNombre" name="contactoNombre"
                                       value="${proveedor.contactoNombre}">
                            </div>
                            
                            <!-- Contacto Teléfono -->
                            <div class="col-md-6 mb-3">
                                <label for="contactoTelefono" class="form-label">Teléfono del Contacto</label>
                                <input type="text" class="form-control" id="contactoTelefono" name="contactoTelefono"
                                       value="${proveedor.contactoTelefono}">
                            </div>
                        </div>
                        
                        <hr class="my-4">
                        
                        <!-- Botones -->
                        <div class="d-flex justify-content-between">
                            <a href="${pageContext.request.contextPath}/proveedor/listado" class="btn btn-secondary">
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
    
    <script>
        $(document).ready(function() {
            $('#formProveedor').validate({
                rules: {
                    nombre: { required: true, minlength: 3 },
                    ruc: { required: true, digits: true, minlength: 11, maxlength: 11 }
                },
                errorClass: "text-danger"
            });
        });
    </script>
    
</layout:layout>