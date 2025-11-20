package co.edu.udec.smoreno.hexagonal.core.service;

import co.edu.udec.smoreno.hexagonal.core.domin.calificacion.ActividadEvaluada;
import co.edu.udec.smoreno.hexagonal.core.domin.calificacion.AsignaturaId;
import co.edu.udec.smoreno.hexagonal.core.domin.calificacion.Calificacion;
import co.edu.udec.smoreno.hexagonal.core.domin.calificacion.CalificacionId;
import co.edu.udec.smoreno.hexagonal.core.domin.calificacion.CarreraId;
import co.edu.udec.smoreno.hexagonal.core.domin.calificacion.DocenteId;
import co.edu.udec.smoreno.hexagonal.core.domin.calificacion.EstudianteId;
import co.edu.udec.smoreno.hexagonal.core.domin.calificacion.FechaCalificacion;
import co.edu.udec.smoreno.hexagonal.core.domin.calificacion.NotaValor;
import co.edu.udec.smoreno.hexagonal.core.domin.calificacion.PeriodoAcademico;
import co.edu.udec.smoreno.hexagonal.core.domin.calificacion.PorcentajeActividad;
import co.edu.udec.smoreno.hexagonal.core.domin.calificacion.UniversidadId;
import co.edu.udec.smoreno.hexagonal.core.domin.exception.NotFoundException;
import co.edu.udec.smoreno.hexagonal.core.domin.exception.ValidationException;
import co.edu.udec.smoreno.hexagonal.core.port.CalificacionRepository;
import co.edu.udec.smoreno.hexagonal.core.service.dto.ActualizarNotaRequest;
import co.edu.udec.smoreno.hexagonal.core.service.dto.ActualizarPorcentajeRequest;
import co.edu.udec.smoreno.hexagonal.core.service.dto.CalificacionDto;
import co.edu.udec.smoreno.hexagonal.core.service.dto.CrearCalificacionRequest;
import co.edu.udec.smoreno.hexagonal.core.service.mappers.CalificacionServiceMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class CalificacionService {
    
    private final CalificacionRepository calificacionRepository;
    
    public CalificacionService(CalificacionRepository calificacionRepository) {
        this.calificacionRepository = calificacionRepository;
    }
    
    public CalificacionDto crearCalificacion(CrearCalificacionRequest request, UUID docenteAutenticadoId) {
        if (docenteAutenticadoId == null) {
            throw new ValidationException("El docente autenticado es requerido para registrar una calificacion");
        }
        
        EstudianteId estudianteId = new EstudianteId(request.getEstudianteId());
        AsignaturaId asignaturaId = new AsignaturaId(request.getAsignaturaId());
        PeriodoAcademico periodo = new PeriodoAcademico(request.getPeriodo());
        
        List<Calificacion> existentes = calificacionRepository
                .findByEstudianteAndAsignaturaAndPeriodo(estudianteId, asignaturaId, periodo);
        
        BigDecimal porcentajeNuevo = request.getPorcentaje();
        BigDecimal porcentajeAcumulado = existentes.stream()
                .map(c -> c.getPorcentaje().getValue())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        if (porcentajeNuevo != null &&
            porcentajeAcumulado.add(porcentajeNuevo).compareTo(new BigDecimal("100")) > 0) {
            throw new ValidationException("La suma de porcentajes de las actividades no puede superar 100");
        }
        
        Calificacion calificacion = Calificacion.create(
                new FechaCalificacion(request.getFecha()),
                estudianteId,
                new DocenteId(docenteAutenticadoId),
                asignaturaId,
                new CarreraId(request.getCarreraId()),
                new UniversidadId(request.getUniversidadId()),
                periodo,
                new ActividadEvaluada(request.getActividadEvaluada()),
                new PorcentajeActividad(request.getPorcentaje()),
                new NotaValor(request.getNota())
        );
        
        calificacion = calificacionRepository.save(calificacion);
        return CalificacionServiceMapper.INSTANCE.toDto(calificacion);
    }
    
    public CalificacionDto actualizarNota(ActualizarNotaRequest request) {
        Calificacion calificacion = calificacionRepository.findById(new CalificacionId(request.getCalificacionId()))
                .orElseThrow(() -> new NotFoundException("Calificacion", request.getCalificacionId()));
        
        calificacion.actualizarNota(
                new NotaValor(request.getNuevaNota()),
                new DocenteId(request.getDocenteId()),
                request.getFechaOperacion() != null ? request.getFechaOperacion() : LocalDate.now()
        );
        
        calificacion = calificacionRepository.save(calificacion);
        return CalificacionServiceMapper.INSTANCE.toDto(calificacion);
    }
    
    public CalificacionDto actualizarPorcentaje(ActualizarPorcentajeRequest request) {
        Calificacion calificacion = calificacionRepository.findById(new CalificacionId(request.getCalificacionId()))
                .orElseThrow(() -> new NotFoundException("Calificacion", request.getCalificacionId()));
        
        EstudianteId estudianteId = calificacion.getEstudianteId();
        AsignaturaId asignaturaId = calificacion.getAsignaturaId();
        PeriodoAcademico periodo = calificacion.getPeriodo();
        CalificacionId calificacionId = calificacion.getId();
        
        List<Calificacion> existentes = calificacionRepository
                .findByEstudianteAndAsignaturaAndPeriodo(estudianteId, asignaturaId, periodo);
        
        BigDecimal porcentajeNuevo = request.getNuevoPorcentaje();
        BigDecimal porcentajeAcumulado = existentes.stream()
                .filter(c -> !c.getId().equals(calificacionId))
                .map(c -> c.getPorcentaje().getValue())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        if (porcentajeNuevo != null &&
            porcentajeAcumulado.add(porcentajeNuevo).compareTo(new BigDecimal("100")) > 0) {
            throw new ValidationException("La suma de porcentajes de las actividades no puede superar 100");
        }
        
        calificacion.actualizarPorcentaje(new PorcentajeActividad(porcentajeNuevo));
        calificacion = calificacionRepository.save(calificacion);
        return CalificacionServiceMapper.INSTANCE.toDto(calificacion);
    }
    
    public void anularCalificacion(UUID calificacionId, boolean fueReportadaEnSistemaAcademico) {
        Calificacion calificacion = calificacionRepository.findById(new CalificacionId(calificacionId))
                .orElseThrow(() -> new NotFoundException("Calificacion", calificacionId));
        
        calificacion.anular(fueReportadaEnSistemaAcademico);
        calificacionRepository.save(calificacion);
    }
    
    @Transactional(readOnly = true)
    public List<CalificacionDto> obtenerCalificacionesEstudianteAsignatura(UUID estudianteIdRaw,
                                                                          UUID asignaturaIdRaw,
                                                                          String periodoRaw) {
        EstudianteId estudianteId = new EstudianteId(estudianteIdRaw);
        AsignaturaId asignaturaId = new AsignaturaId(asignaturaIdRaw);
        PeriodoAcademico periodo = new PeriodoAcademico(periodoRaw);
        
        List<Calificacion> calificaciones = calificacionRepository
                .findByEstudianteAndAsignaturaAndPeriodo(estudianteId, asignaturaId, periodo);
        
        return calificaciones.stream()
                .map(CalificacionServiceMapper.INSTANCE::toDto)
                .toList();
    }
    
    @Transactional(readOnly = true)
    public BigDecimal calcularNotaFinal(UUID estudianteIdRaw, UUID asignaturaIdRaw, String periodoRaw) {
        EstudianteId estudianteId = new EstudianteId(estudianteIdRaw);
        AsignaturaId asignaturaId = new AsignaturaId(asignaturaIdRaw);
        PeriodoAcademico periodo = new PeriodoAcademico(periodoRaw);
        
        List<Calificacion> calificaciones = calificacionRepository
                .findByEstudianteAndAsignaturaAndPeriodo(estudianteId, asignaturaId, periodo);
        
        return calificaciones.stream()
                .map(Calificacion::calcularContribucionNotaFinal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
