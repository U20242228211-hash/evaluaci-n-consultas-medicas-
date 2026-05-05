<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!doctype html>
<html lang="es">
<head>
	<meta charset="UTF-8">
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<title>Acceso denegado</title>
	<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
	<main class="container py-5">
		<div class="alert alert-danger" role="alert">
			<h1 class="h4">Acceso denegado</h1>
			<p class="mb-0">No tienes permisos para ingresar a esta sección.</p>
		</div>
		<a class="btn btn-primary" href="${pageContext.request.contextPath}/">Volver al inicio</a>
	</main>
	<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
