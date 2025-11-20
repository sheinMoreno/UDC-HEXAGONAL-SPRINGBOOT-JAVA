package co.edu.udec.smoreno.hexagonal.core.domin.calificacion;

import co.edu.udec.smoreno.hexagonal.core.domin.DomainEvent;

import java.time.LocalDateTime;

public class CalificacionModificadaEvent implements DomainEvent {
    
    private final CalificacionId calificacionId;
    private final EstudianteId estudianteId;
    private final AsignaturaId asignaturaId;
    private final LocalDateTime occurredOn;
    
    public CalificacionModificadaEvent(
            CalificacionId calificacionId,
            EstudianteId estudianteId,
            AsignaturaId asignaturaId) {
        this(calificacionId, estudianteId, asignaturaId, LocalDateTime.now());
    }
    
    public CalificacionModificadaEvent(
            CalificacionId calificacionId,
            EstudianteId estudianteId,
            AsignaturaId asignaturaId,
            LocalDateTime occurredOn) {
        this.calificacionId = calificacionId;
        this.estudianteId = estudianteId;
        this.asignaturaId = asignaturaId;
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
    
    @Override
    public LocalDateTime occurredOn() {
        return occurredOn;
    }
}

