package org.softprimesolutions.cleanarquniversity.infrastructure.rest.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.softprimesolutions.cleanarquniversity.application.dto.command.AbrirPeriodoAcademicoCommand;
import org.softprimesolutions.cleanarquniversity.application.dto.command.CerrarPeriodoAcademicoCommand;
import org.softprimesolutions.cleanarquniversity.application.dto.command.ReasignarSeccionesProfesorCommand;
import org.softprimesolutions.cleanarquniversity.application.service.GestionAcademicaApplicationService;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.PeriodoAcademico;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST para Gestión Académica
 * Expone endpoints para operaciones administrativas del sistema académico
 */
@Tag(name = "Gestión Académica", description = "API para operaciones administrativas. Todos los IDs de profesores son tipo Long.")
@RestController
@RequestMapping("/api/gestion-academica")
public class GestionAcademicaController {

    private final GestionAcademicaApplicationService gestionAcademicaService;

    public GestionAcademicaController(GestionAcademicaApplicationService gestionAcademicaService) {
        this.gestionAcademicaService = gestionAcademicaService;
    }

    /**
     * Abrir un nuevo periodo académico
     * Solo para administradores
     */
    @Operation(
            summary = "Abrir periodo académico",
            description = "Abre un nuevo periodo académico en el sistema. Solo para administradores."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Periodo abierto exitosamente"),
            @ApiResponse(responseCode = "400", description = "El periodo ya existe o datos inválidos", content = @Content)
    })
    @PostMapping("/periodos/abrir")
    public ResponseEntity<Void> abrirPeriodo(@RequestBody AbrirPeriodoAcademicoCommand command) {
        PeriodoAcademico periodo = new PeriodoAcademico(command.getPeriodo());
        gestionAcademicaService.abrirPeriodoAcademico(periodo);
        return ResponseEntity.ok().build();
    }

    /**
     * Cerrar un periodo académico
     * Solo para administradores
     */
    @Operation(
            summary = "Cerrar periodo académico",
            description = "Cierra un periodo académico en el sistema. Solo para administradores."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Periodo cerrado exitosamente"),
            @ApiResponse(responseCode = "400", description = "El periodo no existe o datos inválidos", content = @Content)
    })
    @PostMapping("/periodos/cerrar")
    public ResponseEntity<Void> cerrarPeriodo(@RequestBody CerrarPeriodoAcademicoCommand command) {
        PeriodoAcademico periodo = new PeriodoAcademico(command.getPeriodo());
        gestionAcademicaService.cerrarPeriodoAcademico(periodo);
        return ResponseEntity.ok().build();
    }

    /**
     * Reasignar todas las secciones de un profesor a otro
     * Solo para administradores
     */
    @Operation(
            summary = "Reasignar secciones de profesor",
            description = "Reasigna todas las secciones de un profesor a otro. Los IDs de profesores son tipo Long."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Secciones reasignadas exitosamente"),
            @ApiResponse(responseCode = "404", description = "Profesor no encontrado", content = @Content),
            @ApiResponse(responseCode = "400", description = "Datos inválidos", content = @Content)
    })
    @PutMapping("/secciones/reasignar-profesor")
    public ResponseEntity<Void> reasignarProfesor(@RequestBody ReasignarSeccionesProfesorCommand command) {
        PeriodoAcademico periodo = new PeriodoAcademico(command.getPeriodo());
        gestionAcademicaService.reasignarSeccionesProfesor(
                command.getProfesorActualId(),
                command.getNuevoProfesorId(),
                periodo
        );
        return ResponseEntity.ok().build();
    }

    /**
     * Generar reporte de ocupación de secciones
     */
    @Operation(
            summary = "Reporte de ocupación de secciones",
            description = "Genera estadísticas de ocupación para un periodo académico específico"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Reporte generado exitosamente",
                    content = @Content(schema = @Schema(implementation = GestionAcademicaApplicationService.ReporteOcupacion.class))
            ),
            @ApiResponse(responseCode = "404", description = "No hay secciones para el periodo", content = @Content)
    })
    @GetMapping("/reportes/ocupacion")
    public ResponseEntity<GestionAcademicaApplicationService.ReporteOcupacion> reporteOcupacion(
            @Parameter(description = "Periodo académico (ej: 2025-1, 2025-2)", required = true, example = "2025-1")
            @RequestParam String periodo) {

        PeriodoAcademico periodoAcademico = new PeriodoAcademico(periodo);
        GestionAcademicaApplicationService.ReporteOcupacion reporte =
                gestionAcademicaService.generarReporteOcupacion(periodoAcademico);

        return ResponseEntity.ok(reporte);
    }
}

