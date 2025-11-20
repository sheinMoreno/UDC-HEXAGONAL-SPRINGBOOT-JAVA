package co.edu.udec.smoreno.hexagonal.entrypoint.rest.v1.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Data
public class CalificacionRequest {
    
    @NotNull(message = "La fecha es requerida")
    private LocalDate fecha;
    
    @NotNull(message = "El estudiante es requerido")
    private UUID estudianteId;
    
    @NotNull(message = "La asignatura es requerida")
    private UUID asignaturaId;
    
    @NotNull(message = "La carrera es requerida")
    private UUID carreraId;
    
    @NotNull(message = "La universidad es requerida")
    private UUID universidadId;
    
    @NotBlank(message = "El periodo academico es requerido")
    private String periodo;
    
    @NotBlank(message = "La actividad evaluada es requerida")
    @Size(min = 3, max = 50, message = "La actividad evaluada debe tener entre 3 y 50 caracteres")
    private String actividadEvaluada;
    
    @NotNull(message = "El porcentaje es requerido")
    @Min(value = 1, message = "El porcentaje minimo es 1")
    @Max(value = 100, message = "El porcentaje maximo es 100")
    private BigDecimal porcentaje;
    
    @NotNull(message = "La nota es requerida")
    @Min(value = 0, message = "La nota minima es 0.0")
    @Max(value = 5, message = "La nota maxima es 5.0")
    private BigDecimal nota;
}

