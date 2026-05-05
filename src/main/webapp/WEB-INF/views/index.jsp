<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!doctype html>
<html lang="es">
<head>
	<meta charset="UTF-8">
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<title>Sistema de Consultas Médicas</title>
	<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
	<main class="container py-5">
		<div class="row justify-content-center">
			<div class="col-lg-8">
				<div class="p-4 border rounded-3">
					<h1 class="mb-3">Sistema de Consultas Médicas</h1>
					<p class="lead">
						Plataforma para gestionar consultas médicas entre administradores, médicos y pacientes.
					</p>
					<div class="d-flex gap-2">
						<a class="btn btn-primary" href="/consultas">Consultas</a>
						<form action="/logout" method="post">
							<input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
							<button type="submit" class="btn btn-outline-secondary">Cerrar sesión</button>
						</form>
					</div>
				</div>
			</div>
		</div>
	</main>
	<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
