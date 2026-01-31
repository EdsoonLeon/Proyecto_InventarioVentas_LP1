<%@ tag language="java" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ attribute name="title" required="false" type="java.lang.String" %>
<%@ attribute name="pageTitle" required="false" type="java.lang.String" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${title != null ? title : 'Sistema de Inventario y Ventas'}</title>
    
    <!-- Bootstrap 5 CSS -->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" />
    
    <!-- Font Awesome -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" />
    
    <!-- SweetAlert2 -->
    <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
    
    <!-- jQuery -->
    <script src="https://code.jquery.com/jquery-3.7.1.js"></script>
    
    <!-- DataTables -->
    <link rel="stylesheet" href="https://cdn.datatables.net/2.3.5/css/dataTables.bootstrap5.min.css" />
    <script src="https://cdn.datatables.net/2.3.5/js/dataTables.min.js"></script>
    <script src="https://cdn.datatables.net/2.3.5/js/dataTables.bootstrap5.min.js"></script>
    
    <!-- jQuery Validate -->
    <script src="https://cdnjs.cloudflare.com/ajax/libs/jquery-validate/1.21.0/jquery.validate.min.js"></script>
    
    <style>
        :root {
            /* Soft Dark Mode Colors */
            --bg-dark: #2c3e50;
            --bg-darker: #34495e;
            --bg-card: #3d5265;
            --text-primary: #ecf0f1;
            --text-secondary: #bdc3c7;
            --border-color: #4a5f7f;
            
            /* Accent Colors */
            --primary-color: #3498db;
            --primary-hover: #2980b9;
            --success-color: #2ecc71;
            --danger-color: #e74c3c;
            --warning-color: #f39c12;
            --info-color: #3498db;
            
            /* Sidebar */
            --sidebar-bg: linear-gradient(180deg, #34495e 0%, #2c3e50 100%);
        }
        
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: var(--bg-dark);
            color: var(--text-primary);
            margin: 0;
            padding: 0;
        }
        
        /* HEADER */
        .header {
            background: linear-gradient(135deg, #34495e 0%, #2c3e50 100%);
            box-shadow: 0 2px 8px rgba(0,0,0,0.2);
            position: fixed;
            top: 0;
            left: 0;
            right: 0;
            z-index: 999;
            border-bottom: 1px solid var(--border-color);
        }
        
        .logo {
            font-size: 24px;
            cursor: pointer;
            transition: all 0.3s;
            color: var(--text-primary);
        }
        
        .logo:hover {
            transform: scale(1.1);
            color: var(--primary-color);
        }
        
        /* SIDEBAR */
        #btn-menu {
            display: none;
        }
        
        .container-menu {
            position: fixed;
            top: 0;
            left: -300px;
            width: 300px;
            height: 100vh;
            background: var(--sidebar-bg);
            transition: all 0.3s;
            z-index: 1000;
            overflow-y: auto;
            border-right: 1px solid var(--border-color);
        }
        
        #btn-menu:checked ~ .container-menu {
            left: 0;
        }
        
        .cont-menu {
            width: 100%;
            padding: 20px;
        }
        
        .cont-menu nav ul {
            list-style: none;
            padding: 0;
        }
        
        .cont-menu nav ul li {
            margin: 10px 0;
        }
        
        .cont-menu nav ul li a {
            display: flex;
            align-items: center;
            gap: 15px;
            padding: 15px 20px;
            color: var(--text-secondary);
            text-decoration: none;
            border-radius: 8px;
            transition: all 0.3s;
        }
        
        .cont-menu nav ul li a:hover {
            background-color: rgba(52, 152, 219, 0.15);
            color: var(--text-primary);
            transform: translateX(5px);
        }
        
        .cont-menu nav ul li a.active {
            background: linear-gradient(90deg, rgba(52, 152, 219, 0.25) 0%, rgba(52, 152, 219, 0.05) 100%);
            color: var(--primary-color);
            border-left: 3px solid var(--primary-color);
        }
        
        .cont-menu nav ul li a i {
            font-size: 18px;
            width: 25px;
        }
        
        .cont-menu label {
            position: absolute;
            top: 20px;
            right: 20px;
            font-size: 28px;
            color: var(--text-primary);
            cursor: pointer;
        }
        
        /* MAIN CONTENT */
        .main-content {
            padding: 110px 30px 30px 30px;
            min-height: 100vh;
        }
        
        /* CARDS */
        .card {
            background-color: var(--bg-card);
            border: 1px solid var(--border-color);
            border-radius: 12px;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
            margin-bottom: 20px;
        }
        
        .card-header {
            background: linear-gradient(135deg, rgba(52, 152, 219, 0.15) 0%, transparent 100%);
            border-bottom: 1px solid var(--border-color);
            font-weight: bold;
            color: var(--primary-color);
        }
        
        /* FORM CONTROLS */
        .form-control, .form-select {
            background-color: var(--bg-darker);
            border: 1px solid var(--border-color);
            color: var(--text-primary);
        }
        
        .form-control:focus, .form-select:focus {
            background-color: var(--bg-darker);
            border-color: var(--primary-color);
            color: var(--text-primary);
            box-shadow: 0 0 0 0.2rem rgba(52, 152, 219, 0.25);
        }
        
        .form-label {
            color: var(--text-primary);
            font-weight: 500;
        }
        
        /* BUTTONS */
        .btn-primary {
            background: linear-gradient(135deg, var(--primary-color) 0%, var(--primary-hover) 100%);
            border: none;
            box-shadow: 0 2px 8px rgba(52, 152, 219, 0.3);
        }
        
        .btn-primary:hover {
            background: linear-gradient(135deg, var(--primary-hover) 0%, #1f6ca0 100%);
            transform: translateY(-2px);
            box-shadow: 0 4px 12px rgba(52, 152, 219, 0.4);
        }
        
        .btn-warning {
            background-color: var(--warning-color);
            border: none;
            color: white;
        }
        
        .btn-warning:hover {
            background-color: #e67e22;
            color: white;
        }
        
        .btn-danger {
            background-color: var(--danger-color);
            border: none;
        }
        
        .btn-danger:hover {
            background-color: #c0392b;
        }
        
        .btn-success {
            background-color: var(--success-color);
            border: none;
        }
        
        .btn-success:hover {
            background-color: #27ae60;
        }
        
        /* TABLE */
        .table {
            font-size: 0.9rem;
            color: var(--text-primary);
        }
        
        .table thead {
            background-color: rgba(52, 152, 219, 0.1);
            border-bottom: 2px solid var(--border-color);
        }
        
        .table thead th {
            color: var(--text-primary);
            font-weight: 600;
            border-color: var(--border-color);
        }
        
        .table tbody tr {
            border-color: var(--border-color);
            transition: all 0.3s;
        }
        
        .table tbody tr:hover {
            background-color: rgba(52, 152, 219, 0.08);
        }
        
        .table tbody td {
            border-color: var(--border-color);
            vertical-align: middle;
        }
        
        /* BADGES */
        .badge {
            padding: 0.5em 0.8em;
            font-weight: 500;
        }
        
        .bg-success {
            background-color: var(--success-color) !important;
        }
        
        .bg-danger {
            background-color: var(--danger-color) !important;
        }
        
        .bg-warning {
            background-color: var(--warning-color) !important;
            color: white !important;
        }
        
        .bg-secondary {
            background-color: #7f8c8d !important;
        }
        
        /* DATATABLE STYLES */
        .dataTables_wrapper {
            color: var(--text-primary);
        }
        
        .dataTables_wrapper .dataTables_filter input,
        .dataTables_wrapper .dataTables_length select {
            background-color: var(--bg-darker);
            border: 1px solid var(--border-color);
            color: var(--text-primary);
            padding: 5px 10px;
            border-radius: 6px;
        }
        
        .dataTables_wrapper .dataTables_info,
        .dataTables_wrapper .dataTables_paginate {
            color: var(--text-secondary);
        }
        
        .page-link {
            background-color: var(--bg-darker);
            border-color: var(--border-color);
            color: var(--text-primary);
        }
        
        .page-link:hover {
            background-color: var(--primary-color);
            border-color: var(--primary-color);
            color: white;
        }
        
        .page-item.active .page-link {
            background-color: var(--primary-color);
            border-color: var(--primary-color);
        }
        
        /* CUSTOM SCROLLBAR */
        ::-webkit-scrollbar {
            width: 10px;
        }
        
        ::-webkit-scrollbar-track {
            background: var(--bg-darker);
        }
        
        ::-webkit-scrollbar-thumb {
            background: var(--border-color);
            border-radius: 5px;
        }
        
        ::-webkit-scrollbar-thumb:hover {
            background: var(--primary-color);
        }
        
        /* RESPONSIVE */
        @media (max-width: 768px) {
            .main-content {
                padding: 100px 15px 20px 15px;
            }
        }
    </style>
</head>
<body>
    <!-- HEADER -->
    <header class="header text-white">
        <div class="d-flex justify-content-between align-items-center p-3">
            <div class="d-flex align-items-center gap-3">
                <div style="width: 75px; height: 75px; background: linear-gradient(135deg, var(--primary-color) 0%, var(--primary-hover) 100%); border-radius: 12px; display: flex; align-items: center; justify-content: center; box-shadow: 0 4px 12px rgba(52, 152, 219, 0.3);">
                    <i class="fas fa-boxes" style="font-size: 40px; color: white;"></i>
                </div>
                <label for="btn-menu" class="mb-0">
                    <i class="fa-solid fa-bars logo"></i>
                </label>
            </div>
            <h4 class="m-0" style="color: var(--text-primary);">${pageTitle != null ? pageTitle : 'Bienvenido'}</h4>
            <div class="d-flex align-items-center gap-2">
                <div style="width: 45px; height: 45px; background: linear-gradient(135deg, var(--primary-color) 0%, var(--primary-hover) 100%); border-radius: 50%; display: flex; align-items: center; justify-content: center; font-weight: bold; color: white;">
                    ${usuario.nombres.substring(0,1)}${usuario.apellidos.substring(0,1)}
                </div>
                <div class="d-none d-md-block">
                    <small class="d-block" style="color: var(--text-primary);">${usuario.nombres} ${usuario.apellidos}</small>
                    <small style="color: var(--text-secondary);">${usuario.nombreRol}</small>
                </div>
            </div>
        </div>
    </header>

    <!-- SIDEBAR MENU -->
    <input type="checkbox" id="btn-menu">
    <div class="container-menu">
        <div class="cont-menu">
            <nav>
                <ul>
                    <!-- ========================================= -->
                    <!-- CAMBIO 1: DASHBOARD - Admin y Vendedor   -->
                    <!-- ========================================= -->
                    <c:if test="${sessionScope.rol == 'Administrador' || sessionScope.rol == 'Vendedor'}">
                        <li>
                            <a href="${pageContext.request.contextPath}/dashboard" 
                               class="${fn:contains(pageContext.request.servletPath, 'dashboard') ? 'active' : ''}">
                                <i class="fa-solid fa-house"></i> Dashboard
                            </a>
                        </li>
                    </c:if>
                    
                    <!-- ============================================= -->
                    <!-- CAMBIO 2: INVENTARIO - Admin y Almacenero    -->
                    <!-- ============================================= -->
                    <c:if test="${sessionScope.rol == 'Administrador' || sessionScope.rol == 'Almacenero'}">
                        <li class="mt-3">
                            <small style="color: var(--text-secondary); font-size: 0.75rem; font-weight: 600;">INVENTARIO</small>
                        </li>
                        
                        <li>
                            <a href="${pageContext.request.contextPath}/producto/listado" 
                               class="${fn:contains(pageContext.request.servletPath, 'producto') ? 'active' : ''}">
                                <i class="fa-solid fa-box"></i> Productos
                            </a>
                        </li>
                        
                        <li>
                            <a href="${pageContext.request.contextPath}/categoria/listado" 
                               class="${fn:contains(pageContext.request.servletPath, 'categoria') ? 'active' : ''}">
                                <i class="fa-solid fa-tags"></i> Categorías
                            </a>
                        </li>
                        
                        <li>
                            <a href="${pageContext.request.contextPath}/proveedor/listado" 
                               class="${fn:contains(pageContext.request.servletPath, 'proveedor') ? 'active' : ''}">
                                <i class="fa-solid fa-truck"></i> Proveedores
                            </a>
                        </li>
                    </c:if>
                    
                    <!-- ========================================= -->
                    <!-- CAMBIO 3: VENTAS - Admin y Vendedor      -->
                    <!-- ========================================= -->
                    <c:if test="${sessionScope.rol == 'Administrador' || sessionScope.rol == 'Vendedor'}">
                        <li class="mt-3">
                            <small style="color: var(--text-secondary); font-size: 0.75rem; font-weight: 600;">VENTAS</small>
                        </li>
                        
                        <li>
                            <a href="${pageContext.request.contextPath}/venta/listado" 
                               class="${fn:contains(pageContext.request.servletPath, 'venta') ? 'active' : ''}">
                                <i class="fa-solid fa-shopping-cart"></i> Ventas
                            </a>
                        </li>
                        
                        <li>
                            <a href="${pageContext.request.contextPath}/cliente/listado" 
                               class="${fn:contains(pageContext.request.servletPath, 'cliente') ? 'active' : ''}">
                                <i class="fa-solid fa-users"></i> Clientes
                            </a>
                        </li>
                    </c:if>
                    
                    <!-- ======================================= -->
                    <!-- CAMBIO 4: ADMINISTRACIÓN - Solo Admin  -->
                    <!-- ======================================= -->
                    <c:if test="${sessionScope.rol == 'Administrador'}">
                        <li class="mt-3">
                            <small style="color: var(--text-secondary); font-size: 0.75rem; font-weight: 600;">ADMINISTRACIÓN</small>
                        </li>
                        
                        <li>
                            <a href="${pageContext.request.contextPath}/usuario/listado" 
                               class="${fn:contains(pageContext.request.servletPath, 'usuario/listado') || fn:contains(pageContext.request.servletPath, 'usuario/nuevo') || fn:contains(pageContext.request.servletPath, 'usuario/edicion') ? 'active' : ''}">
                                <i class="fa-solid fa-user-shield"></i> Usuarios
                            </a>
                        </li>
                    </c:if>
                    
                    <!-- ======================================== -->
                    <!-- CAMBIO 5: MI CUENTA - Todos los usuarios -->
                    <!-- (Nueva sección agregada)                 -->
                    <!-- ======================================== -->
                    <li class="mt-3">
                        <small style="color: var(--text-secondary); font-size: 0.75rem; font-weight: 600;">MI CUENTA</small>
                    </li>
                    
                    <li>
                        <a href="${pageContext.request.contextPath}/usuario/perfil" 
                           class="${fn:contains(pageContext.request.servletPath, 'usuario/perfil') ? 'active' : ''}">
                            <i class="fa-solid fa-user"></i> Mi Perfil
                        </a>
                    </li>
                    
                    <!-- ======================================== -->
                    <!-- CERRAR SESIÓN - Todos                    -->
                    <!-- ======================================== -->
                    <li class="mt-4 pt-3" style="border-top: 1px solid var(--border-color);">
                        <form action="${pageContext.request.contextPath}/login" method="post" class="m-0">
                            <input type="hidden" name="action" value="logout">
                            <button type="submit" class="btn btn-link text-decoration-none w-100 text-start p-0" style="background: none; border: none;">
                                <a class="d-flex align-items-center gap-3" style="color: var(--danger-color); padding: 15px 20px;">
                                    <i class="fa-solid fa-right-from-bracket"></i> Cerrar Sesión
                                </a>
                            </button>
                        </form>
                    </li>
                </ul>
            </nav>
            <label for="btn-menu" class="text-right">
                <i class="fa-solid fa-xmark logo"></i>
            </label>
        </div>
    </div>

    <!-- MAIN CONTENT -->
    <main class="main-content">
        <div class="container-fluid">
            <jsp:doBody></jsp:doBody>
        </div>
    </main>
    
    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js"></script>
    
    <!-- Mostrar alertas de sesión -->
    <c:if test="${not empty sessionScope.alert}">
        ${sessionScope.alert}
        <c:remove var="alert" scope="session"/>
    </c:if>
    
    <c:if test="${not empty sessionScope.mensaje}">
        <script>
            <c:choose>
                <c:when test="${sessionScope.tipoMensaje == 'success'}">
                    const Toast = Swal.mixin({
                        toast: true,
                        position: 'top-end',
                        showConfirmButton: false,
                        timer: 3000,
                        timerProgressBar: true,
                        background: '#3d5265',
                        color: '#ecf0f1',
                        didOpen: (toast) => {
                            toast.onmouseenter = Swal.stopTimer;
                            toast.onmouseleave = Swal.resumeTimer;
                        }
                    });
                    Toast.fire({
                        icon: 'success',
                        title: '${sessionScope.mensaje}'
                    });
                </c:when>
                <c:when test="${sessionScope.tipoMensaje == 'error'}">
                    Swal.fire({
                        title: 'Error',
                        text: '${sessionScope.mensaje}',
                        icon: 'error',
                        background: '#3d5265',
                        color: '#ecf0f1'
                    });
                </c:when>
                <c:when test="${sessionScope.tipoMensaje == 'warning'}">
                    Swal.fire({
                        title: 'Advertencia',
                        text: '${sessionScope.mensaje}',
                        icon: 'warning',
                        background: '#3d5265',
                        color: '#ecf0f1'
                    });
                </c:when>
            </c:choose>
        </script>
        <c:remove var="mensaje" scope="session"/>
        <c:remove var="tipoMensaje" scope="session"/>
    </c:if>
</body>
</html>
