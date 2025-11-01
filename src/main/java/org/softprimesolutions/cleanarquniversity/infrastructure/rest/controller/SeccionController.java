package org.softprimesolutions.cleanarquniversity.infrastructure.rest.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.softprimesolutions.cleanarquniversity.application.dto.command.AgregarSeccionCommand;
import org.softprimesolutions.cleanarquniversity.application.dto.response.SeccionResponse;
import org.softprimesolutions.cleanarquniversity.application.mapper.SeccionMapper;
import org.softprimesolutions.cleanarquniversity.application.port.in.AgregarSeccionUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.BuscarSeccionPorIdUseCase;
import org.softprimesolutions.cleanarquniversity.application.service.SeccionApplicationService;
import org.softprimesolutions.cleanarquniversity.domain.entity.Seccion;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para Secciones
 */
@Tag(name = "Secciones", description = "API para gestión de secciones")
@RestController
@RequestMapping("/api/secciones")
public class SeccionController {

    private final AgregarSeccionUseCase agregarSeccionUseCase;
    private final BuscarSeccionPorIdUseCase buscarSeccionPorIdUseCase;
    private final SeccionApplicationService seccionApplicationService;

    public SeccionController(
            AgregarSeccionUseCase agregarSeccionUseCase,
            BuscarSeccionPorIdUseCase buscarSeccionPorIdUseCase,
            SeccionApplicationService seccionApplicationService) {
        this.agregarSeccionUseCase = agregarSeccionUseCase;
        this.buscarSeccionPorIdUseCase = buscarSeccionPorIdUseCase;
        this.seccionApplicationService = seccionApplicationService;
    }

    @Operation(summary = "Agregar nueva sección", description = "Agrega una nueva sección de un curso")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Sección agregada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "404", description = "Curso o Profesor no encontrado")
    })
    @PostMapping
    public ResponseEntity<SeccionResponse> agregar(@RequestBody AgregarSeccionCommand command) {
        Seccion seccion = agregarSeccionUseCase.ejecutar(command);
        SeccionResponse response = SeccionMapper.toResponse(seccion);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Buscar sección por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Sección encontrada"),
            @ApiResponse(responseCode = "404", description = "Sección no encontrada")
    })
    @GetMapping("/{id}")
    public ResponseEntity<SeccionResponse> buscarPorId(
            @Parameter(description = "ID de la sección") @PathVariable Long id) {
        Seccion seccion = buscarSeccionPorIdUseCase.ejecutar(id);
        SeccionResponse response = SeccionMapper.toResponse(seccion);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Listar secciones por curso")
    @GetMapping("/curso/{cursoId}")
    public ResponseEntity<List<SeccionResponse>> listarPorCurso(
            @Parameter(description = "ID del curso") @PathVariable Long cursoId) {
        List<Seccion> secciones = seccionApplicationService.listarPorCurso(cursoId);
        List<SeccionResponse> responses = secciones.stream()
                .map(SeccionMapper::toResponse)
                .toList();
        return ResponseEntity.ok(responses);
    }
}

