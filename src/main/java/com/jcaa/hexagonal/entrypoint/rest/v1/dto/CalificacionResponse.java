package co.edu.udec.smoreno.hexagonal.entrypoint.rest.v1.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CalificacionResponse {
    
    private UUID id;
    private LocalDate fecha;
    private UUID estudianteId;
    private UUID docenteId;
    private UUID asignaturaId;
    private UUID carreraId;
    private UUID universidadId;
    private String periodo;
    private String actividadEvaluada;
    private BigDecimal porcentaje;
    private BigDecimal nota;
    private boolean anulada;
    private boolean cerrada;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

