package org.softprimesolutions.cleanarquniversity.infrastructure.rest.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.softprimesolutions.cleanarquniversity.application.dto.command.AgregarCarreraCommand;
import org.softprimesolutions.cleanarquniversity.application.dto.response.CarreraResponse;
import org.softprimesolutions.cleanarquniversity.application.mapper.CarreraMapper;
import org.softprimesolutions.cleanarquniversity.application.port.in.AgregarCarreraUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.BuscarCarreraPorIdUseCase;
import org.softprimesolutions.cleanarquniversity.application.service.CarreraApplicationService;
import org.softprimesolutions.cleanarquniversity.domain.entity.Carrera;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para Carreras
 */
@Tag(name = "Carreras", description = "API para gestión de carreras")
@RestController
@RequestMapping("/api/carreras")
public class CarreraController {

    private final AgregarCarreraUseCase agregarCarreraUseCase;
    private final BuscarCarreraPorIdUseCase buscarCarreraPorIdUseCase;
    private final CarreraApplicationService carreraApplicationService;

    public CarreraController(
            AgregarCarreraUseCase agregarCarreraUseCase,
            BuscarCarreraPorIdUseCase buscarCarreraPorIdUseCase,
            CarreraApplicationService carreraApplicationService) {
        this.agregarCarreraUseCase = agregarCarreraUseCase;
        this.buscarCarreraPorIdUseCase = buscarCarreraPorIdUseCase;
        this.carreraApplicationService = carreraApplicationService;
    }

    @Operation(summary = "Agregar nueva carrera", description = "Agrega una nueva carrera a una facultad")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Carrera agregada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "404", description = "Facultad no encontrada")
    })
    @PostMapping
    public ResponseEntity<CarreraResponse> agregar(@RequestBody AgregarCarreraCommand command) {
        Carrera carrera = agregarCarreraUseCase.ejecutar(command);
        CarreraResponse response = CarreraMapper.toResponse(carrera);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Buscar carrera por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Carrera encontrada"),
            @ApiResponse(responseCode = "404", description = "Carrera no encontrada")
    })
    @GetMapping("/{id}")
    public ResponseEntity<CarreraResponse> buscarPorId(
            @Parameter(description = "ID de la carrera") @PathVariable Long id) {
        Carrera carrera = buscarCarreraPorIdUseCase.ejecutar(id);
        CarreraResponse response = CarreraMapper.toResponse(carrera);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Listar carreras por facultad")
    @GetMapping("/facultad/{facultadId}")
    public ResponseEntity<List<CarreraResponse>> listarPorFacultad(
            @Parameter(description = "ID de la facultad") @PathVariable Long facultadId) {
        List<Carrera> carreras = carreraApplicationService.listarPorFacultad(facultadId);
        List<CarreraResponse> responses = carreras.stream()
                .map(CarreraMapper::toResponse)
                .toList();
        return ResponseEntity.ok(responses);
    }
}

