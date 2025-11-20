package co.edu.udec.smoreno.hexagonal.entrypoint.rest.v1.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ActualizarNotaCalificacionRequest {
    
    @NotNull(message = "La nueva nota es requerida")
    @Min(value = 0, message = "La nota minima es 0.0")
    @Max(value = 5, message = "La nota maxima es 5.0")
    private BigDecimal nuevaNota;
    
    private LocalDate fechaOperacion;
}

