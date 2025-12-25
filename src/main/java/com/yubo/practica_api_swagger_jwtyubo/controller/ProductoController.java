package com.yubo.practica_api_swagger_jwtyubo.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@Tag(name = "Controlador de Productos", description = "Protegidos para la gestión de productos")
public class ProductoController {

	// necesita permison

	@Operation(
			summary = "Listar productos",
			description = "Retorna el listado de productos. REQUIERE un token JWT válido en la cabecera Authorization.",
			security = { @SecurityRequirement(name = "bearerAuth") }
	)

	@ApiResponse(responseCode = "200", description = "Listado obtenido correctamente")
	@ApiResponse(responseCode = "403", description = "Acceso denegado - Token inválido o inexistente")
	@GetMapping("productos/producto")
	// http://localhost:9000/productos/producto
	public String findEquiposByproducto(){
		return "Listado del producto ";
	}
}
