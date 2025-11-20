package co.edu.udec.smoreno.hexagonal.entrypoint.rest.v1;

import co.edu.udec.smoreno.hexagonal.core.service.CalificacionService;
import co.edu.udec.smoreno.hexagonal.core.service.dto.ActualizarNotaRequest;
import co.edu.udec.smoreno.hexagonal.core.service.dto.ActualizarPorcentajeRequest;
import co.edu.udec.smoreno.hexagonal.core.service.dto.CalificacionDto;
import co.edu.udec.smoreno.hexagonal.core.service.dto.CrearCalificacionRequest;
import co.edu.udec.smoreno.hexagonal.entrypoint.rest.v1.dto.ActualizarNotaCalificacionRequest;
import co.edu.udec.smoreno.hexagonal.entrypoint.rest.v1.dto.ActualizarPorcentajeCalificacionRequest;
import co.edu.udec.smoreno.hexagonal.entrypoint.rest.v1.dto.CalificacionRequest;
import co.edu.udec.smoreno.hexagonal.entrypoint.rest.v1.dto.CalificacionResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/calificaciones")
@Tag(name = "Calificaciones", description = "Gestion de calificaciones de estudiantes")
@SecurityRequirement(name = "bearerAuth")
public class CalificacionController {
    
    private final CalificacionService calificacionService;
    
    public CalificacionController(CalificacionService calificacionService) {
        this.calificacionService = calificacionService;
    }
    
    @PostMapping
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Crear calificacion", description = "Registrar una nueva calificacion para un estudiante")
    public ResponseEntity<CalificacionResponse> crearCalificacion(@Valid @RequestBody CalificacionRequest request,
                                                                  Authentication authentication) {
        UUID docenteId = UUID.fromString(authentication.getName());
        
        CrearCalificacionRequest serviceRequest = new CrearCalificacionRequest();
        serviceRequest.setFecha(request.getFecha());
        serviceRequest.setEstudianteId(request.getEstudianteId());
        serviceRequest.setAsignaturaId(request.getAsignaturaId());
        serviceRequest.setCarreraId(request.getCarreraId());
        serviceRequest.setUniversidadId(request.getUniversidadId());
        serviceRequest.setPeriodo(request.getPeriodo());
        serviceRequest.setActividadEvaluada(request.getActividadEvaluada());
        serviceRequest.setPorcentaje(request.getPorcentaje());
        serviceRequest.setNota(request.getNota());
        
        CalificacionDto dto = calificacionService.crearCalificacion(serviceRequest, docenteId);
        return new ResponseEntity<>(toResponse(dto), HttpStatus.CREATED);
    }
    
    @PutMapping("/{id}/nota")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Actualizar nota", description = "Actualizar la nota de una calificacion existente")
    public ResponseEntity<CalificacionResponse> actualizarNota(@PathVariable("id") UUID id,
                                                               @Valid @RequestBody ActualizarNotaCalificacionRequest request,
                                                               Authentication authentication) {
        UUID docenteId = UUID.fromString(authentication.getName());
        
        ActualizarNotaRequest serviceRequest = new ActualizarNotaRequest();
        serviceRequest.setCalificacionId(id);
        serviceRequest.setDocenteId(docenteId);
        serviceRequest.setNuevaNota(request.getNuevaNota());
        serviceRequest.setFechaOperacion(request.getFechaOperacion());
        
        CalificacionDto dto = calificacionService.actualizarNota(serviceRequest);
        return ResponseEntity.ok(toResponse(dto));
    }
    
    @PutMapping("/{id}/porcentaje")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Actualizar porcentaje", description = "Actualizar el porcentaje de una calificacion existente")
    public ResponseEntity<CalificacionResponse> actualizarPorcentaje(@PathVariable("id") UUID id,
                                                                     @Valid @RequestBody ActualizarPorcentajeCalificacionRequest request) {
        ActualizarPorcentajeRequest serviceRequest = new ActualizarPorcentajeRequest();
        serviceRequest.setCalificacionId(id);
        serviceRequest.setNuevoPorcentaje(request.getNuevoPorcentaje());
        
        CalificacionDto dto = calificacionService.actualizarPorcentaje(serviceRequest);
        return ResponseEntity.ok(toResponse(dto));
    }
    
    @PostMapping("/{id}/anular")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Anular calificacion", description = "Anular una calificacion (solo rol administrativo)")
    public ResponseEntity<Void> anularCalificacion(@PathVariable("id") UUID id,
                                                   @RequestParam(name = "reportada", defaultValue = "false") boolean fueReportada) {
        calificacionService.anularCalificacion(id, fueReportada);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/estudiantes/{estudianteId}/asignaturas/{asignaturaId}")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Listar calificaciones de un estudiante en una asignatura",
            description = "Obtiene las calificaciones de un estudiante en una asignatura para un periodo dado")
    public ResponseEntity<List<CalificacionResponse>> obtenerCalificaciones(
            @PathVariable UUID estudianteId,
            @PathVariable UUID asignaturaId,
            @RequestParam String periodo) {
        
        List<CalificacionDto> calificaciones = calificacionService
                .obtenerCalificacionesEstudianteAsignatura(estudianteId, asignaturaId, periodo);
        
        List<CalificacionResponse> response = calificaciones.stream()
                .map(this::toResponse)
                .toList();
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/estudiantes/{estudianteId}/asignaturas/{asignaturaId}/nota-final")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Calcular nota final", description = "Calcula la nota definitiva de un estudiante en una asignatura")
    public ResponseEntity<BigDecimal> calcularNotaFinal(
            @PathVariable UUID estudianteId,
            @PathVariable UUID asignaturaId,
            @RequestParam String periodo) {
        BigDecimal notaFinal = calificacionService.calcularNotaFinal(estudianteId, asignaturaId, periodo);
        return ResponseEntity.ok(notaFinal);
    }
    
    private CalificacionResponse toResponse(CalificacionDto dto) {
        return CalificacionResponse.builder()
                .id(dto.getId())
                .fecha(dto.getFecha())
                .estudianteId(dto.getEstudianteId())
                .docenteId(dto.getDocenteId())
                .asignaturaId(dto.getAsignaturaId())
                .carreraId(dto.getCarreraId())
                .universidadId(dto.getUniversidadId())
                .periodo(dto.getPeriodo())
                .actividadEvaluada(dto.getActividadEvaluada())
                .porcentaje(dto.getPorcentaje())
                .nota(dto.getNota())
                .anulada(dto.isAnulada())
                .cerrada(dto.isCerrada())
                .createdAt(dto.getCreatedAt())
                .updatedAt(dto.getUpdatedAt())
                .build();
    }
}
