package co.edu.udec.smoreno.hexagonal.core.domin.calificacion;

import co.edu.udec.smoreno.hexagonal.core.domin.DomainEvent;

import java.time.LocalDateTime;

public class PorcentajeActualizadoEvent implements DomainEvent {
    
    private final CalificacionId calificacionId;
    private final EstudianteId estudianteId;
    private final AsignaturaId asignaturaId;
    private final PorcentajeActividad nuevoPorcentaje;
    private final LocalDateTime occurredOn;
    
    public PorcentajeActualizadoEvent(
            CalificacionId calificacionId,
            EstudianteId estudianteId,
            AsignaturaId asignaturaId,
            PorcentajeActividad nuevoPorcentaje) {
        this(calificacionId, estudianteId, asignaturaId, nuevoPorcentaje, LocalDateTime.now());
    }
    
    public PorcentajeActualizadoEvent(
            CalificacionId calificacionId,
            EstudianteId estudianteId,
            AsignaturaId asignaturaId,
            PorcentajeActividad nuevoPorcentaje,
            LocalDateTime occurredOn) {
        this.calificacionId = calificacionId;
        this.estudianteId = estudianteId;
        this.asignaturaId = asignaturaId;
        this.nuevoPorcentaje = nuevoPorcentaje;
        this.occurredOn = occurredOn;
    }
    
    public CalificacionId getCalificacionId() {
        return calificacionId;
    }
    
    public EstudianteId getEstudianteId() {
        return estudianteId;
    }
    
    public AsignaturaId getAsignaturaId() {
        return asignaturaId;
    }
    
    public PorcentajeActividad getNuevoPorcentaje() {
        return nuevoPorcentaje;
    }
    
    @Override
    public LocalDateTime occurredOn() {
        return occurredOn;
    }
}

