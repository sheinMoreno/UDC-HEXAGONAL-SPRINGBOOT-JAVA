package co.edu.udec.smoreno.hexagonal.core.domin.calificacion;

import co.edu.udec.smoreno.hexagonal.core.domin.DomainEvent;

import java.time.LocalDateTime;

public class CalificacionCreadaEvent implements DomainEvent {
    
    private final CalificacionId calificacionId;
    private final EstudianteId estudianteId;
    private final AsignaturaId asignaturaId;
    private final ActividadEvaluada actividadEvaluada;
    private final NotaValor nota;
    private final PorcentajeActividad porcentaje;
    private final LocalDateTime occurredOn;
    
    public CalificacionCreadaEvent(
            CalificacionId calificacionId,
            EstudianteId estudianteId,
            AsignaturaId asignaturaId,
            ActividadEvaluada actividadEvaluada,
            NotaValor nota,
            PorcentajeActividad porcentaje) {
        this(calificacionId, estudianteId, asignaturaId, actividadEvaluada, nota, porcentaje, LocalDateTime.now());
    }
    
    public CalificacionCreadaEvent(
            CalificacionId calificacionId,
            EstudianteId estudianteId,
            AsignaturaId asignaturaId,
            ActividadEvaluada actividadEvaluada,
            NotaValor nota,
            PorcentajeActividad porcentaje,
            LocalDateTime occurredOn) {
        this.calificacionId = calificacionId;
        this.estudianteId = estudianteId;
        this.asignaturaId = asignaturaId;
        this.actividadEvaluada = actividadEvaluada;
        this.nota = nota;
        this.porcentaje = porcentaje;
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
    
    public ActividadEvaluada getActividadEvaluada() {
        return actividadEvaluada;
    }
    
    public NotaValor getNota() {
        return nota;
    }
    
    public PorcentajeActividad getPorcentaje() {
        return porcentaje;
    }
    
    @Override
    public LocalDateTime occurredOn() {
        return occurredOn;
    }
}

