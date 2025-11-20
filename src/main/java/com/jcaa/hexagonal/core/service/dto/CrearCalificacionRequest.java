package co.edu.udec.smoreno.hexagonal.core.service.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Data
public class CrearCalificacionRequest {
    
    private LocalDate fecha;
    private UUID estudianteId;
    private UUID asignaturaId;
    private UUID carreraId;
    private UUID universidadId;
    private String periodo;
    private String actividadEvaluada;
    private BigDecimal porcentaje;
    private BigDecimal nota;
}

