package co.edu.udec.smoreno.hexagonal.entrypoint.rest.v1.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ActualizarPorcentajeCalificacionRequest {
    
    @NotNull(message = "El nuevo porcentaje es requerido")
    @Min(value = 1, message = "El porcentaje minimo es 1")
    @Max(value = 100, message = "El porcentaje maximo es 100")
    private BigDecimal nuevoPorcentaje;
}

