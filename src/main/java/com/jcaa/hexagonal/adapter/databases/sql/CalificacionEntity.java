package co.edu.udec.smoreno.hexagonal.adapter.databases.sql;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "calificaciones")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CalificacionEntity {
    
    @Id
    @Column(name = "id", columnDefinition = "UUID")
    private UUID id;
    
    @Column(name = "fecha", nullable = false)
    private LocalDate fecha;
    
    @Column(name = "estudiante_id", nullable = false, columnDefinition = "UUID")
    private UUID estudianteId;
    
    @Column(name = "docente_id", nullable = false, columnDefinition = "UUID")
    private UUID docenteId;
    
    @Column(name = "asignatura_id", nullable = false, columnDefinition = "UUID")
    private UUID asignaturaId;
    
    @Column(name = "carrera_id", nullable = false, columnDefinition = "UUID")
    private UUID carreraId;
    
    @Column(name = "universidad_id", nullable = false, columnDefinition = "UUID")
    private UUID universidadId;
    
    @Column(name = "periodo", nullable = false, length = 20)
    private String periodo;
    
    @Column(name = "actividad_evaluada", nullable = false, length = 50)
    private String actividadEvaluada;
    
    @Column(name = "porcentaje", nullable = false, precision = 5, scale = 2)
    private BigDecimal porcentaje;
    
    @Column(name = "nota", nullable = false, precision = 3, scale = 2)
    private BigDecimal nota;
    
    @Column(name = "anulada", nullable = false)
    private Boolean anulada;
    
    @Column(name = "cerrada", nullable = false)
    private Boolean cerrada;
    
    @Column(name = "created_at", nullable = false, columnDefinition = "TIMESTAMP WITH TIME ZONE")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at", columnDefinition = "TIMESTAMP WITH TIME ZONE")
    private LocalDateTime updatedAt;
    
    @Column(name = "anulada_at", columnDefinition = "TIMESTAMP WITH TIME ZONE")
    private LocalDateTime anuladaAt;
}

