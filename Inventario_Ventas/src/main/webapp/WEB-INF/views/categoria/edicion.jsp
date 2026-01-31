<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="layout" %>

<layout:layout title="Editar Categoría - Sistema de Inventario" pageTitle="Editar Categoría">
    
    <div class="row justify-content-center">
        <div class="col-lg-8">
            <div class="card">
                <div class="card-header py-3">
                    <h6 class="m-0 font-weight-bold">
                        <i class="fas fa-edit me-2"></i> Editar Categoría
                    </h6>
                </div>
                <div class="card-body">
                    <form action="${pageContext.request.contextPath}/categoria/actualizar" method="post" id="formCategoria">
                        <input type="hidden" name="id" value="${categoria.idCategoria}">
                        
                        <!-- Nombre -->
                        <div class="mb-3">
                            <label for="nombre" class="form-label">Nombre *</label>
                            <input type="text" class="form-control" id="nombre" name="nombre" required
                                   value="${categoria.nombre}">
                        </div>
                        
                        <!-- Descripción -->
                        <div class="mb-3">
                            <label for="descripcion" class="form-label">Descripción</label>
                            <textarea class="form-control" id="descripcion" name="descripcion" rows="3">${categoria.descripcion}</textarea>
                        </div>
                        
                        <hr class="my-4">
                        
                        <!-- Botones -->
                        <div class="d-flex justify-content-between">
                            <a href="${pageContext.request.contextPath}/categoria/listado" class="btn btn-secondary">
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
            $('#formCategoria').validate({
                rules: {
                    nombre: { required: true, minlength: 3 }
                },
                errorClass: "text-danger"
            });
        });
    </script>
    
</layout:layout>