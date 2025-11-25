package org.softprimesolutions.cleanarquniversity.infrastructure.rest.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.softprimesolutions.cleanarquniversity.application.dto.command.CrearMatriculaCommand;
import org.softprimesolutions.cleanarquniversity.application.dto.command.RegistrarPagoCommand;
import org.softprimesolutions.cleanarquniversity.application.dto.response.MatriculaResponse;
import org.softprimesolutions.cleanarquniversity.application.service.MatriculaApplicationService;
import org.softprimesolutions.cleanarquniversity.application.service.MatriculaCompletoApplicationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Matrículas", description = "API para gestión de matrículas")
@RestController
@RequestMapping("/matriculas")
public class MatriculaController {

    private final MatriculaApplicationService matriculaApplicationService;
    private final MatriculaCompletoApplicationService matriculaCompletoApplicationService;

    public MatriculaController(
            MatriculaApplicationService matriculaApplicationService,
            MatriculaCompletoApplicationService matriculaCompletoApplicationService) {
        this.matriculaApplicationService = matriculaApplicationService;
        this.matriculaCompletoApplicationService = matriculaCompletoApplicationService;
    }

    @Operation(summary = "Crear nueva matrícula", description = "Crea una nueva matrícula sin registrar pago")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Matrícula creada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos", content = @Content),
            @ApiResponse(responseCode = "409", description = "El estudiante ya está matriculado", content = @Content)
    })
    @PostMapping
    public ResponseEntity<MatriculaResponse> crear(@RequestBody CrearMatriculaCommand command) {
        MatriculaResponse response = matriculaCompletoApplicationService.crearMatricula(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Crear matrícula con pago", description = "Crea una matrícula y registra el pago inicial")
    @PostMapping("/con-pago")
    public ResponseEntity<MatriculaResponse> crearConPago(@RequestBody MatriculaConPagoRequest request) {
        // Primero crear la matrícula
        MatriculaResponse matricula = matriculaCompletoApplicationService.crearMatricula(request.getMatriculaCommand());

        // Luego registrar el pago si se proporcionó
        if (request.getPagoCommand() != null) {
            // Asignar el ID de la matrícula recién creada al comando de pago
            request.getPagoCommand().setMatriculaId(matricula.getId());
            matricula = matriculaCompletoApplicationService.registrarPago(request.getPagoCommand());
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(matricula);
    }

    @Operation(summary = "Anular matrícula", description = "Anula una matrícula existente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Matrícula anulada exitosamente"),
            @ApiResponse(responseCode = "404", description = "Matrícula no encontrada", content = @Content),
            @ApiResponse(responseCode = "400", description = "No se puede anular la matrícula", content = @Content)
    })
    @PutMapping("/{id}/anular")
    public ResponseEntity<Void> anular(
            @Parameter(description = "ID de la matrícula", required = true, example = "1")
            @PathVariable Long id) {
        matriculaApplicationService.anularMatricula(id);
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Cerrar periodo de matrícula", description = "Cierra el periodo de matrículas (solo administradores)")
    @PostMapping("/cerrar-periodo")
    public ResponseEntity<Void> cerrarPeriodo(@RequestBody CerrarPeriodoRequest request) {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).build();
    }

    public static class MatriculaConPagoRequest {
        private CrearMatriculaCommand matriculaCommand;
        private RegistrarPagoCommand pagoCommand;

        public CrearMatriculaCommand getMatriculaCommand() {
            return matriculaCommand;
        }

        public void setMatriculaCommand(CrearMatriculaCommand matriculaCommand) {
            this.matriculaCommand = matriculaCommand;
        }

        public RegistrarPagoCommand getPagoCommand() {
            return pagoCommand;
        }

        public void setPagoCommand(RegistrarPagoCommand pagoCommand) {
            this.pagoCommand = pagoCommand;
        }
    }

    public static class CerrarPeriodoRequest {
        private String periodoAcademico;

        public String getPeriodoAcademico() {
            return periodoAcademico;
        }

        public void setPeriodoAcademico(String periodoAcademico) {
            this.periodoAcademico = periodoAcademico;
        }
    }
}

