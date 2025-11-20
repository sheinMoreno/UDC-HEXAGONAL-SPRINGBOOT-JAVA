package co.edu.udec.smoreno.hexagonal.core.service.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Data
public class ActualizarNotaRequest {
    
    private UUID calificacionId;
    private UUID docenteId;
    private BigDecimal nuevaNota;
    private LocalDate fechaOperacion;
}

