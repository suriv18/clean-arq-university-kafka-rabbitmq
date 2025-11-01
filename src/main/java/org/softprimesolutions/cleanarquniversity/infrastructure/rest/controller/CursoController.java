package org.softprimesolutions.cleanarquniversity.infrastructure.rest.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.softprimesolutions.cleanarquniversity.application.dto.command.CrearCursoCommand;
import org.softprimesolutions.cleanarquniversity.application.dto.response.CursoResponse;
import org.softprimesolutions.cleanarquniversity.application.mapper.CursoMapper;
import org.softprimesolutions.cleanarquniversity.application.port.in.BuscarCursoPorIdUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.CrearCursoUseCase;
import org.softprimesolutions.cleanarquniversity.application.service.CursoApplicationService;
import org.softprimesolutions.cleanarquniversity.domain.entity.Curso;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Controlador REST para Cursos
 */
@Tag(name = "Cursos", description = "API para gestión de cursos")
@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    private final CrearCursoUseCase crearCursoUseCase;
    private final BuscarCursoPorIdUseCase buscarCursoPorIdUseCase;
    private final CursoApplicationService cursoApplicationService;

    public CursoController(
            CrearCursoUseCase crearCursoUseCase,
            BuscarCursoPorIdUseCase buscarCursoPorIdUseCase,
            CursoApplicationService cursoApplicationService) {
        this.crearCursoUseCase = crearCursoUseCase;
        this.buscarCursoPorIdUseCase = buscarCursoPorIdUseCase;
        this.cursoApplicationService = cursoApplicationService;
    }

    @Operation(summary = "Crear nuevo curso", description = "Crea un nuevo curso en el sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Curso creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "404", description = "Carrera no encontrada")
    })
    @PostMapping
    public ResponseEntity<CursoResponse> crear(@RequestBody CrearCursoCommand command) {
        Curso curso = crearCursoUseCase.ejecutar(command);
        CursoResponse response = CursoMapper.toResponse(curso);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Buscar curso por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Curso encontrado"),
            @ApiResponse(responseCode = "404", description = "Curso no encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<CursoResponse> buscarPorId(
            @Parameter(description = "ID del curso") @PathVariable Long id) {
        Curso curso = buscarCursoPorIdUseCase.ejecutar(id);
        CursoResponse response = CursoMapper.toResponse(curso);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Listar cursos por carrera")
    @GetMapping("/carrera/{carreraId}")
    public ResponseEntity<List<CursoResponse>> listarPorCarrera(
            @Parameter(description = "ID de la carrera") @PathVariable Long carreraId) {
        List<Curso> cursos = cursoApplicationService.listarPorCarrera(carreraId);
        List<CursoResponse> responses = cursos.stream()
                .map(CursoMapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }
}