<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="layout" %>

<layout:layout title="Editar Producto - Sistema de Inventario" pageTitle="Editar Producto">
    
    <div class="row justify-content-center">
        <div class="col-lg-10">
            <div class="card">
                <div class="card-header py-3">
                    <h6 class="m-0 font-weight-bold">
                        <i class="fas fa-edit me-2"></i> Editar Producto
                    </h6>
                </div>
                <div class="card-body">
                    <form action="${pageContext.request.contextPath}/producto/actualizar" method="post" id="formProducto">
                        <input type="hidden" name="id" value="${producto.idProducto}">
                        
                        <div class="row">
                            <!-- Código -->
                            <div class="col-md-6 mb-3">
                                <label for="codigo" class="form-label">Código *</label>
                                <input type="text" class="form-control" id="codigo" name="codigo" required 
                                       value="${producto.codigo}">
                            </div>
                            
                            <!-- Nombre -->
                            <div class="col-md-6 mb-3">
                                <label for="nombre" class="form-label">Nombre del Producto *</label>
                                <input type="text" class="form-control" id="nombre" name="nombre" required
                                       value="${producto.nombre}">
                            </div>
                        </div>
                        
                        <!-- Descripción -->
                        <div class="mb-3">
                            <label for="descripcion" class="form-label">Descripción</label>
                            <textarea class="form-control" id="descripcion" name="descripcion" rows="3">${producto.descripcion}</textarea>
                        </div>
                        
                        <div class="row">
                            <!-- Categoría -->
                            <div class="col-md-6 mb-3">
                                <label for="idCategoria" class="form-label">Categoría *</label>
                                <select class="form-select" id="idCategoria" name="idCategoria" required>
                                    <option value="">Seleccione una categoría</option>
                                    <c:forEach var="categoria" items="${lstCategoria}">
                                        <option value="${categoria.idCategoria}" 
                                                ${categoria.idCategoria == producto.idCategoria ? 'selected' : ''}>
                                            ${categoria.nombre}
                                        </option>
                                    </c:forEach>
                                </select>
                            </div>
                            
                            <!-- Proveedor -->
                            <div class="col-md-6 mb-3">
                                <label for="idProveedor" class="form-label">Proveedor *</label>
                                <select class="form-select" id="idProveedor" name="idProveedor" required>
                                    <option value="">Seleccione un proveedor</option>
                                    <c:forEach var="proveedor" items="${lstProveedor}">
                                        <option value="${proveedor.idProveedor}"
                                                ${proveedor.idProveedor == producto.idProveedor ? 'selected' : ''}>
                                            ${proveedor.nombre}
                                        </option>
                                    </c:forEach>
                                </select>
                            </div>
                        </div>
                        
                        <div class="row">
                            <!-- Precio Compra -->
                            <div class="col-md-6 mb-3">
                                <label for="precioCompra" class="form-label">Precio de Compra (S/) *</label>
                                <input type="number" class="form-control" id="precioCompra" name="precioCompra" 
                                       step="0.01" min="0" required value="${producto.precioCompra}">
                            </div>
                            
                            <!-- Precio Venta -->
                            <div class="col-md-6 mb-3">
                                <label for="precioVenta" class="form-label">Precio de Venta (S/) *</label>
                                <input type="number" class="form-control" id="precioVenta" name="precioVenta" 
                                       step="0.01" min="0" required value="${producto.precioVenta}">
                            </div>
                        </div>
                        
                        <div class="row">
                            <!-- Stock Mínimo -->
                            <div class="col-md-6 mb-3">
                                <label for="stockMinimo" class="form-label">Stock Mínimo *</label>
                                <input type="number" class="form-control" id="stockMinimo" name="stockMinimo" 
                                       min="0" required value="${producto.stockMinimo}">
                            </div>
                            
                            <!-- Stock Máximo -->
                            <div class="col-md-6 mb-3">
                                <label for="stockMaximo" class="form-label">Stock Máximo *</label>
                                <input type="number" class="form-control" id="stockMaximo" name="stockMaximo" 
                                       min="0" required value="${producto.stockMaximo}">
                            </div>
                        </div>
                        
                        <!-- Stock Actual (solo lectura) -->
                        <div class="mb-3">
                            <label class="form-label">Stock Actual</label>
                            <input type="text" class="form-control" value="${producto.stockActual}" readonly>
                            <small class="text-muted">El stock actual se actualiza con las ventas</small>
                        </div>
                        
                        <!-- Imagen URL -->
                        <div class="mb-3">
                            <label for="imagen" class="form-label">URL de Imagen</label>
                            <input type="text" class="form-control" id="imagen" name="imagen" value="${producto.imagen}">
                        </div>
                        
                        <hr class="my-4">
                        
                        <!-- Botones -->
                        <div class="d-flex justify-content-between">
                            <a href="${pageContext.request.contextPath}/producto/listado" class="btn btn-secondary">
                                <i class="fas fa-times me-2"></i> Cancelar
                            </a>
                            <button type="submit" class="btn btn-primary">
                                <i class="fas fa-save me-2"></i> Actualizar Producto
                            </button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
    
    <script>
        $(document).ready(function() {
            $('#formProducto').validate({
                rules: {
                    codigo: { required: true, minlength: 3 },
                    nombre: { required: true, minlength: 3 },
                    idCategoria: { required: true },
                    idProveedor: { required: true },
                    precioCompra: { required: true, min: 0 },
                    precioVenta: { required: true, min: 0 },
                    stockMinimo: { required: true, min: 0 },
                    stockMaximo: { required: true, min: 0 }
                },
                errorClass: "text-danger"
            });
        });
    </script>
    
</layout:layout>
