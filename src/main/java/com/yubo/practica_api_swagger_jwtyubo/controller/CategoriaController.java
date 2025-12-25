package com.yubo.practica_api_swagger_jwtyubo.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@Tag(name = "Controlador de Categorías", description = "Públicos para la gestión de categorías (Acceso sin Token)")
public class CategoriaController {

	// no necesita permison
	@Operation(summary = "Listar categorías", description = "Retorna un mensaje con el listado de categorías. Es público.")
	@ApiResponse(responseCode = "200", description = "Operación exitosa")
	@GetMapping("categorias/categoria")
	// http://localhost:9000/categorias/categoria
	public String findEquiposBycategoria(){
		return "Listado de la categoria ";
	}
}
