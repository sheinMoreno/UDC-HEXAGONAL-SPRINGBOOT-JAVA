package co.edu.udec.smoreno.hexagonal.core.domin.calificacion;

import co.edu.udec.smoreno.hexagonal.core.domin.AggregateRoot;
import co.edu.udec.smoreno.hexagonal.core.domin.exception.ValidationException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

public class Calificacion extends AggregateRoot {
    
    private CalificacionId id;
    private FechaCalificacion fecha;
    private EstudianteId estudianteId;
    private DocenteId docenteId;
    private AsignaturaId asignaturaId;
    private CarreraId carreraId;
    private UniversidadId universidadId;
    private PeriodoAcademico periodo;
    private ActividadEvaluada actividadEvaluada;
    private PorcentajeActividad porcentaje;
    private NotaValor nota;
    
    private boolean anulada;
    private boolean cerrada;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime anuladaAt;
    
    private Calificacion() {
        // Constructor para reconstitucion/JPA
    }
    
    private Calificacion(
            CalificacionId id,
            FechaCalificacion fecha,
            EstudianteId estudianteId,
            DocenteId docenteId,
            AsignaturaId asignaturaId,
            CarreraId carreraId,
            UniversidadId universidadId,
            PeriodoAcademico periodo,
            ActividadEvaluada actividadEvaluada,
            PorcentajeActividad porcentaje,
            NotaValor nota,
            boolean anulada,
            boolean cerrada,
            LocalDateTime createdAt,
            LocalDateTime updatedAt,
            LocalDateTime anuladaAt) {
        this.id = Objects.requireNonNull(id, "El id de la calificacion es requerido");
        this.fecha = Objects.requireNonNull(fecha, "La fecha de la calificacion es requerida");
        this.estudianteId = Objects.requireNonNull(estudianteId, "El estudiante es requerido");
        this.docenteId = Objects.requireNonNull(docenteId, "El docente es requerido");
        this.asignaturaId = Objects.requireNonNull(asignaturaId, "La asignatura es requerida");
        this.carreraId = Objects.requireNonNull(carreraId, "La carrera es requerida");
        this.universidadId = Objects.requireNonNull(universidadId, "La universidad es requerida");
        this.periodo = Objects.requireNonNull(periodo, "El periodo academico es requerido");
        this.actividadEvaluada = Objects.requireNonNull(actividadEvaluada, "La actividad evaluada es requerida");
        this.porcentaje = Objects.requireNonNull(porcentaje, "El porcentaje es requerido");
        this.nota = Objects.requireNonNull(nota, "La nota es requerida");
        this.anulada = anulada;
        this.cerrada = cerrada;
        this.createdAt = createdAt != null ? createdAt : LocalDateTime.now();
        this.updatedAt = updatedAt;
        this.anuladaAt = anuladaAt;
        
        ensureFechaDentroDePeriodo();
    }
    
    public static Calificacion create(
            FechaCalificacion fecha,
            EstudianteId estudianteId,
            DocenteId docenteId,
            AsignaturaId asignaturaId,
            CarreraId carreraId,
            UniversidadId universidadId,
            PeriodoAcademico periodo,
            ActividadEvaluada actividadEvaluada,
            PorcentajeActividad porcentaje,
            NotaValor nota) {
        
        Calificacion calificacion = new Calificacion(
                CalificacionId.newId(),
                fecha,
                estudianteId,
                docenteId,
                asignaturaId,
                carreraId,
                universidadId,
                periodo,
                actividadEvaluada,
                porcentaje,
                nota,
                false,
                false,
                LocalDateTime.now(),
                null,
                null
        );
        
        calificacion.addDomainEvent(new CalificacionCreadaEvent(
                calificacion.id,
                calificacion.estudianteId,
                calificacion.asignaturaId,
                calificacion.actividadEvaluada,
                calificacion.nota,
                calificacion.porcentaje
        ));
        
        return calificacion;
    }
    
    public static Calificacion reconstitute(
            CalificacionId id,
            FechaCalificacion fecha,
            EstudianteId estudianteId,
            DocenteId docenteId,
            AsignaturaId asignaturaId,
            CarreraId carreraId,
            UniversidadId universidadId,
            PeriodoAcademico periodo,
            ActividadEvaluada actividadEvaluada,
            PorcentajeActividad porcentaje,
            NotaValor nota,
            boolean anulada,
            boolean cerrada,
            LocalDateTime createdAt,
            LocalDateTime updatedAt,
            LocalDateTime anuladaAt) {
        return new Calificacion(
                id,
                fecha,
                estudianteId,
                docenteId,
                asignaturaId,
                carreraId,
                universidadId,
                periodo,
                actividadEvaluada,
                porcentaje,
                nota,
                anulada,
                cerrada,
                createdAt,
                updatedAt,
                anuladaAt
        );
    }
    
    private void ensureFechaDentroDePeriodo() {
        LocalDate fechaValor = fecha.getValue();
        if (!periodo.contieneFecha(fechaValor)) {
            throw new ValidationException("La fecha de la calificacion debe estar dentro del periodo academico");
        }
    }
    
    private void ensureNoAnulada() {
        if (anulada) {
            throw new ValidationException("La calificacion ya fue anulada");
        }
    }
    
    private void ensureNoCerrada() {
        if (cerrada) {
            throw new ValidationException("La calificacion pertenece a un periodo cerrado");
        }
    }
    
    private void ensureDocenteAutorizado(DocenteId docenteOperacion) {
        if (docenteOperacion == null || !this.docenteId.equals(docenteOperacion)) {
            throw new ValidationException("Solo el docente asignado puede modificar la calificacion");
        }
    }
    
    private void markUpdated() {
        this.updatedAt = LocalDateTime.now();
    }
    
    public void actualizarNota(NotaValor nuevaNota, DocenteId docenteOperacion, LocalDate fechaOperacion) {
        Objects.requireNonNull(nuevaNota, "La nueva nota es requerida");
        Objects.requireNonNull(fechaOperacion, "La fecha de operacion es requerida");
        
        ensureNoAnulada();
        ensureNoCerrada();
        ensureDocenteAutorizado(docenteOperacion);
        
        if (!periodo.contieneFecha(fechaOperacion)) {
            throw new ValidationException("No se puede modificar la nota fuera del periodo academico");
        }
        
        if (this.nota.equals(nuevaNota)) {
            return;
        }
        
        this.nota = nuevaNota;
        markUpdated();
        
        addDomainEvent(new CalificacionModificadaEvent(
                id,
                estudianteId,
                asignaturaId
        ));
    }
    
    public void actualizarPorcentaje(PorcentajeActividad nuevoPorcentaje) {
        Objects.requireNonNull(nuevoPorcentaje, "El nuevo porcentaje es requerido");
        
        ensureNoAnulada();
        ensureNoCerrada();
        
        if (this.porcentaje.equals(nuevoPorcentaje)) {
            return;
        }
        
        this.porcentaje = nuevoPorcentaje;
        markUpdated();
        
        addDomainEvent(new PorcentajeActualizadoEvent(
                id,
                estudianteId,
                asignaturaId,
                nuevoPorcentaje
        ));
    }
    
    public void anular(boolean fueReportadaEnSistemaAcademico) {
        ensureNoAnulada();
        
        if (fueReportadaEnSistemaAcademico) {
            throw new ValidationException("No es posible anular una calificacion ya reportada en el sistema academico");
        }
        
        this.anulada = true;
        this.anuladaAt = LocalDateTime.now();
        markUpdated();
        
        addDomainEvent(new CalificacionAnuladaEvent(
                id,
                estudianteId,
                asignaturaId
        ));
    }
    
    public void cerrarCalificacion() {
        ensureNoCerrada();
        this.cerrada = true;
        markUpdated();
    }
    
    public boolean estaAnulada() {
        return anulada;
    }
    
    public boolean estaCerrada() {
        return cerrada;
    }
    
    public BigDecimal calcularContribucionNotaFinal() {
        if (anulada) {
            return BigDecimal.ZERO;
        }
        BigDecimal porcentajeDecimal = porcentaje.getValue().divide(new BigDecimal("100"), 4, RoundingMode.HALF_UP);
        return nota.getValue().multiply(porcentajeDecimal).setScale(2, RoundingMode.HALF_UP);
    }
    
    public boolean apruebaConNotaMinima(BigDecimal notaAprobatoria) {
        Objects.requireNonNull(notaAprobatoria, "La nota aprobatoria es requerida");
        return nota.getValue().compareTo(notaAprobatoria) >= 0;
    }
    
    public CalificacionId getId() {
        return id;
    }
    
    public FechaCalificacion getFecha() {
        return fecha;
    }
    
    public EstudianteId getEstudianteId() {
        return estudianteId;
    }
    
    public DocenteId getDocenteId() {
        return docenteId;
    }
    
    public AsignaturaId getAsignaturaId() {
        return asignaturaId;
    }
    
    public CarreraId getCarreraId() {
        return carreraId;
    }
    
    public UniversidadId getUniversidadId() {
        return universidadId;
    }
    
    public PeriodoAcademico getPeriodo() {
        return periodo;
    }
    
    public ActividadEvaluada getActividadEvaluada() {
        return actividadEvaluada;
    }
    
    public PorcentajeActividad getPorcentaje() {
        return porcentaje;
    }
    
    public NotaValor getNota() {
        return nota;
    }
    
    public boolean isAnulada() {
        return anulada;
    }
    
    public boolean isCerrada() {
        return cerrada;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public LocalDateTime getAnuladaAt() {
        return anuladaAt;
    }
}

