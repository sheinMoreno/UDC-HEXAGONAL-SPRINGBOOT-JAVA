package co.edu.udec.smoreno.hexagonal.core.service.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class ActualizarPorcentajeRequest {
    
    private UUID calificacionId;
    private BigDecimal nuevoPorcentaje;
}

