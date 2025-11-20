package co.edu.udec.smoreno.hexagonal.adapter.databases.sql.mappers;

import co.edu.udec.smoreno.hexagonal.adapter.databases.sql.CalificacionEntity;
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
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CalificacionEntityMapper {
    
    CalificacionEntityMapper INSTANCE = Mappers.getMapper(CalificacionEntityMapper.class);
    
    default CalificacionEntity toEntity(Calificacion domain) {
        if (domain == null) {
            return null;
        }
        
        CalificacionEntity.CalificacionEntityBuilder builder = CalificacionEntity.builder()
                .id(domain.getId().getValue())
                .fecha(domain.getFecha().getValue())
                .estudianteId(domain.getEstudianteId().getValue())
                .docenteId(domain.getDocenteId().getValue())
                .asignaturaId(domain.getAsignaturaId().getValue())
                .carreraId(domain.getCarreraId().getValue())
                .universidadId(domain.getUniversidadId().getValue())
                .periodo(domain.getPeriodo().getValue())
                .actividadEvaluada(domain.getActividadEvaluada().getValue())
                .porcentaje(domain.getPorcentaje().getValue())
                .nota(domain.getNota().getValue())
                .anulada(domain.isAnulada())
                .cerrada(domain.isCerrada())
                .createdAt(domain.getCreatedAt())
                .updatedAt(domain.getUpdatedAt())
                .anuladaAt(domain.getAnuladaAt());
        
        return builder.build();
    }
    
    default Calificacion toDomain(CalificacionEntity entity) {
        if (entity == null) {
            return null;
        }
        
        return Calificacion.reconstitute(
                new CalificacionId(entity.getId()),
                new FechaCalificacion(entity.getFecha()),
                new EstudianteId(entity.getEstudianteId()),
                new DocenteId(entity.getDocenteId()),
                new AsignaturaId(entity.getAsignaturaId()),
                new CarreraId(entity.getCarreraId()),
                new UniversidadId(entity.getUniversidadId()),
                new PeriodoAcademico(entity.getPeriodo()),
                new ActividadEvaluada(entity.getActividadEvaluada()),
                new PorcentajeActividad(entity.getPorcentaje()),
                new NotaValor(entity.getNota()),
                entity.getAnulada() != null && entity.getAnulada(),
                entity.getCerrada() != null && entity.getCerrada(),
                entity.getCreatedAt(),
                entity.getUpdatedAt(),
                entity.getAnuladaAt()
        );
    }
    
    default void updateEntity(Calificacion domain, CalificacionEntity entity) {
        if (domain == null || entity == null) {
            return;
        }
        
        entity.setFecha(domain.getFecha().getValue());
        entity.setEstudianteId(domain.getEstudianteId().getValue());
        entity.setDocenteId(domain.getDocenteId().getValue());
        entity.setAsignaturaId(domain.getAsignaturaId().getValue());
        entity.setCarreraId(domain.getCarreraId().getValue());
        entity.setUniversidadId(domain.getUniversidadId().getValue());
        entity.setPeriodo(domain.getPeriodo().getValue());
        entity.setActividadEvaluada(domain.getActividadEvaluada().getValue());
        entity.setPorcentaje(domain.getPorcentaje().getValue());
        entity.setNota(domain.getNota().getValue());
        entity.setAnulada(domain.isAnulada());
        entity.setCerrada(domain.isCerrada());
        entity.setUpdatedAt(domain.getUpdatedAt());
        entity.setAnuladaAt(domain.getAnuladaAt());
    }
}

