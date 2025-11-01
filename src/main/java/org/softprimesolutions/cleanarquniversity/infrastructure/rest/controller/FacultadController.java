package org.softprimesolutions.cleanarquniversity.infrastructure.rest.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.softprimesolutions.cleanarquniversity.application.dto.command.CrearFacultadCommand;
import org.softprimesolutions.cleanarquniversity.application.dto.response.FacultadResponse;
import org.softprimesolutions.cleanarquniversity.application.mapper.FacultadMapper;
import org.softprimesolutions.cleanarquniversity.application.port.in.BuscarFacultadPorIdUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.CrearFacultadUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.ListarFacultadesActivasUseCase;
import org.softprimesolutions.cleanarquniversity.domain.entity.Facultad;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Controlador REST para Facultades
 */
@Tag(name = "Facultades", description = "API para gestión de facultades")
@RestController
@RequestMapping("/api/facultades")
public class FacultadController {

    private final CrearFacultadUseCase crearFacultadUseCase;
    private final BuscarFacultadPorIdUseCase buscarFacultadPorIdUseCase;
    private final ListarFacultadesActivasUseCase listarFacultadesActivasUseCase;

    public FacultadController(
            CrearFacultadUseCase crearFacultadUseCase,
            BuscarFacultadPorIdUseCase buscarFacultadPorIdUseCase,
            ListarFacultadesActivasUseCase listarFacultadesActivasUseCase) {
        this.crearFacultadUseCase = crearFacultadUseCase;
        this.buscarFacultadPorIdUseCase = buscarFacultadPorIdUseCase;
        this.listarFacultadesActivasUseCase = listarFacultadesActivasUseCase;
    }

    @Operation(summary = "Crear nueva facultad", description = "Crea una nueva facultad en el sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Facultad creada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @PostMapping
    public ResponseEntity<FacultadResponse> crear(@RequestBody CrearFacultadCommand command) {
        Facultad facultad = crearFacultadUseCase.ejecutar(command);
        FacultadResponse response = FacultadMapper.toResponse(facultad);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Buscar facultad por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Facultad encontrada"),
            @ApiResponse(responseCode = "404", description = "Facultad no encontrada")
    })
    @GetMapping("/{id}")
    public ResponseEntity<FacultadResponse> buscarPorId(
            @Parameter(description = "ID de la facultad") @PathVariable Long id) {
        Facultad facultad = buscarFacultadPorIdUseCase.ejecutar(id);
        FacultadResponse response = FacultadMapper.toResponse(facultad);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Listar facultades activas")
    @GetMapping
    public ResponseEntity<List<FacultadResponse>> listarActivas() {
        List<Facultad> facultades = listarFacultadesActivasUseCase.ejecutar();
        List<FacultadResponse> responses = facultades.stream()
                .map(FacultadMapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }
}