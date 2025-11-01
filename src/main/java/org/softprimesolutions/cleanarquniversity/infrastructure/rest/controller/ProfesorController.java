package org.softprimesolutions.cleanarquniversity.infrastructure.rest.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.softprimesolutions.cleanarquniversity.application.dto.command.CrearProfesorCommand;
import org.softprimesolutions.cleanarquniversity.application.dto.response.ProfesorResponse;
import org.softprimesolutions.cleanarquniversity.application.mapper.ProfesorMapper;
import org.softprimesolutions.cleanarquniversity.application.port.in.BuscarProfesorPorIdUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.CrearProfesorUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.ListarProfesoresActivosUseCase;
import org.softprimesolutions.cleanarquniversity.domain.entity.Profesor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Controlador REST para Profesores
 * Endpoints para gestión completa de profesores
 */
@Tag(name = "Profesores", description = "API para gestión de profesores")
@RestController
@RequestMapping("/api/profesores")
public class ProfesorController {

    private final CrearProfesorUseCase crearProfesorUseCase;
    private final BuscarProfesorPorIdUseCase buscarProfesorPorIdUseCase;
    private final ListarProfesoresActivosUseCase listarProfesoresActivosUseCase;

    public ProfesorController(
            CrearProfesorUseCase crearProfesorUseCase,
            BuscarProfesorPorIdUseCase buscarProfesorPorIdUseCase,
            ListarProfesoresActivosUseCase listarProfesoresActivosUseCase) {
        this.crearProfesorUseCase = crearProfesorUseCase;
        this.buscarProfesorPorIdUseCase = buscarProfesorPorIdUseCase;
        this.listarProfesoresActivosUseCase = listarProfesoresActivosUseCase;
    }

    @Operation(summary = "Crear nuevo profesor", description = "Crea un nuevo profesor en el sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Profesor creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @PostMapping
    public ResponseEntity<ProfesorResponse> crear(@RequestBody CrearProfesorCommand command) {
        Profesor profesor = crearProfesorUseCase.ejecutar(command);
        ProfesorResponse response = ProfesorMapper.toResponse(profesor);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Buscar profesor por ID", description = "Obtiene un profesor por su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Profesor encontrado"),
            @ApiResponse(responseCode = "404", description = "Profesor no encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ProfesorResponse> buscarPorId(
            @Parameter(description = "ID del profesor") @PathVariable Long id) {
        Profesor profesor = buscarProfesorPorIdUseCase.ejecutar(id);
        ProfesorResponse response = ProfesorMapper.toResponse(profesor);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Listar profesores activos")
    @GetMapping
    public ResponseEntity<List<ProfesorResponse>> listarActivos() {
        List<Profesor> profesores = listarProfesoresActivosUseCase.ejecutar();
        List<ProfesorResponse> responses = profesores.stream()
                .map(ProfesorMapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }
}

