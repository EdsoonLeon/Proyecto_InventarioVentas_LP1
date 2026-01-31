<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="layout" %>
<layout:layout title="Detalle Venta" pageTitle="Detalle de Venta">
<div class="card"><div class="card-header py-3"><h6 class="m-0 font-weight-bold"><i class="fas fa-receipt me-2"></i> Detalle #${venta.numeroVenta}</h6></div>
<div class="card-body"><div class="row mb-4"><div class="col-md-6"><h6>Cliente</h6><p>${venta.nombreCliente}</p></div>
<div class="col-md-6"><h6>Información</h6><p>Fecha: ${venta.fechaVenta}<br>Total: S/ ${venta.total}</p></div></div>
<h6>Productos</h6><table class="table table-bordered"><thead><tr><th>Producto</th><th>Cantidad</th><th>Precio</th><th>Subtotal</th></tr></thead>
<tbody><c:forEach var="det" items="${venta.detalles}"><tr><td>${det.nombreProducto}</td><td>${det.cantidad}</td><td>S/ ${det.precioUnitario}</td><td>S/ ${det.subtotal}</td></tr></c:forEach></tbody></table>
<hr><a href="${pageContext.request.contextPath}/venta/listado" class="btn btn-secondary"><i class="fas fa-arrow-left me-2"></i> Volver</a></div></div>
</layout:layout>
