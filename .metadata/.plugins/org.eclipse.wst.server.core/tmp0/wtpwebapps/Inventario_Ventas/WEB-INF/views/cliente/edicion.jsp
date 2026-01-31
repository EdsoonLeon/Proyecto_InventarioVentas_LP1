<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="layout" %>

<layout:layout title="Editar Cliente" pageTitle="Editar Cliente">
    <div class="row justify-content-center">
        <div class="col-lg-10">
            <div class="card">
                <div class="card-header py-3">
                    <h6 class="m-0 font-weight-bold"><i class="fas fa-edit me-2"></i> Editar Cliente</h6>
                </div>
                <div class="card-body">
                    <form action="${pageContext.request.contextPath}/cliente/actualizar" method="post">
                        <input type="hidden" name="id" value="${cliente.idCliente}">
                        <div class="row">
                            <div class="col-md-6 mb-3">
                                <label class="form-label">Tipo de Documento *</label>
                                <select class="form-select" name="tipoDocumento" required>
                                    <option value="DNI" ${cliente.tipoDocumento == 'DNI' ? 'selected' : ''}>DNI</option>
                                    <option value="RUC" ${cliente.tipoDocumento == 'RUC' ? 'selected' : ''}>RUC</option>
                                    <option value="CE" ${cliente.tipoDocumento == 'CE' ? 'selected' : ''}>CE</option>
                                </select>
                            </div>
                            <div class="col-md-6 mb-3">
                                <label class="form-label">Número de Documento *</label>
                                <input type="text" class="form-control" name="numeroDocumento" value="${cliente.numeroDocumento}" required>
                            </div>
                        </div>
                        <div class="row">
                            <div class="col-md-6 mb-3">
                                <label class="form-label">Nombres *</label>
                                <input type="text" class="form-control" name="nombres" value="${cliente.nombres}" required>
                            </div>
                            <div class="col-md-6 mb-3">
                                <label class="form-label">Apellidos *</label>
                                <input type="text" class="form-control" name="apellidos" value="${cliente.apellidos}" required>
                            </div>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Razón Social</label>
                            <input type="text" class="form-control" name="razonSocial" value="${cliente.razonSocial}">
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Dirección</label>
                            <textarea class="form-control" name="direccion" rows="2">${cliente.direccion}</textarea>
                        </div>
                        <div class="row">
                            <div class="col-md-6 mb-3">
                                <label class="form-label">Teléfono</label>
                                <input type="text" class="form-control" name="telefono" value="${cliente.telefono}">
                            </div>
                            <div class="col-md-6 mb-3">
                                <label class="form-label">Email</label>
                                <input type="email" class="form-control" name="email" value="${cliente.email}">
                            </div>
                        </div>
                        <hr class="my-4">
                        <div class="d-flex justify-content-between">
                            <a href="${pageContext.request.contextPath}/cliente/listado" class="btn btn-secondary">
                                <i class="fas fa-times me-2"></i> Cancelar
                            </a>
                            <button type="submit" class="btn btn-primary">
                                <i class="fas fa-save me-2"></i> Actualizar Cliente
                            </button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</layout:layout>
