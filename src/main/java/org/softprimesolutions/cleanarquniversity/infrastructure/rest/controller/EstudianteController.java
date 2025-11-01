package org.softprimesolutions.cleanarquniversity.infrastructure.rest.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.softprimesolutions.cleanarquniversity.application.dto.command.CrearEstudianteCommand;
import org.softprimesolutions.cleanarquniversity.application.dto.response.EstudianteResponse;
import org.softprimesolutions.cleanarquniversity.application.mapper.EstudianteMapper;
import org.softprimesolutions.cleanarquniversity.application.service.EstudianteApplicationService;
import org.softprimesolutions.cleanarquniversity.domain.entity.Estudiante;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Tag(name = "Estudiantes", description = "API para gestión de estudiantes")
@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    private final EstudianteApplicationService estudianteApplicationService;

    public EstudianteController(EstudianteApplicationService estudianteApplicationService) {
        this.estudianteApplicationService = estudianteApplicationService;
    }

    @Operation(summary = "Crear nuevo estudiante", description = "Crea un nuevo estudiante en el sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Estudiante creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @PostMapping
    public ResponseEntity<EstudianteResponse> crear(@RequestBody CrearEstudianteCommand command) {
        Estudiante estudiante = estudianteApplicationService.ejecutar(command);
        EstudianteResponse response = EstudianteMapper.toResponse(estudiante);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/registro-completo")
    public ResponseEntity<EstudianteResponse> registrarCompleto(@RequestBody CrearEstudianteCommand command) {
        EstudianteResponse response = estudianteApplicationService.registrarEstudianteCompleto(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Buscar estudiante por ID", description = "Obtiene un estudiante por su ID (Long)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Estudiante encontrado"),
            @ApiResponse(responseCode = "404", description = "Estudiante no encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<EstudianteResponse> buscarPorId(@Parameter(description = "ID del estudiante") @PathVariable Long id) {
        Estudiante estudiante = estudianteApplicationService.ejecutar(id);
        EstudianteResponse response = EstudianteMapper.toResponse(estudiante);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Listar estudiantes activos")
    @GetMapping
    public ResponseEntity<List<EstudianteResponse>> listarActivos() {
        List<Estudiante> estudiantes = estudianteApplicationService.ejecutar();
        List<EstudianteResponse> responses = estudiantes.stream()
                .map(EstudianteMapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @PutMapping("/{id}/cambiar-carrera")
    public ResponseEntity<Void> cambiarCarrera(@PathVariable Long id, @RequestBody CambioCarreraRequest request) {
        estudianteApplicationService.procesarCambioCarrera(id, request.getNuevaCarreraId());
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/graduar")
    public ResponseEntity<Void> graduar(@PathVariable Long id) {
        estudianteApplicationService.procesarGraduacion(id);
        return ResponseEntity.ok().build();
    }

    public static class CambioCarreraRequest {
        private Long nuevaCarreraId;

        public Long getNuevaCarreraId() {
            return nuevaCarreraId;
        }

        public void setNuevaCarreraId(Long nuevaCarreraId) {
            this.nuevaCarreraId = nuevaCarreraId;
        }
    }
}

