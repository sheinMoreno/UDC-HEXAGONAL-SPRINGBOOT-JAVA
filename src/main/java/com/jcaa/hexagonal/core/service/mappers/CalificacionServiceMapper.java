package co.edu.udec.smoreno.hexagonal.core.service.mappers;

import co.edu.udec.smoreno.hexagonal.core.domin.calificacion.Calificacion;
import co.edu.udec.smoreno.hexagonal.core.service.dto.CalificacionDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CalificacionServiceMapper {
    
    CalificacionServiceMapper INSTANCE = Mappers.getMapper(CalificacionServiceMapper.class);
    
    @Mapping(target = "id", expression = "java(domain.getId().getValue())")
    @Mapping(target = "fecha", expression = "java(domain.getFecha().getValue())")
    @Mapping(target = "estudianteId", expression = "java(domain.getEstudianteId().getValue())")
    @Mapping(target = "docenteId", expression = "java(domain.getDocenteId().getValue())")
    @Mapping(target = "asignaturaId", expression = "java(domain.getAsignaturaId().getValue())")
    @Mapping(target = "carreraId", expression = "java(domain.getCarreraId().getValue())")
    @Mapping(target = "universidadId", expression = "java(domain.getUniversidadId().getValue())")
    @Mapping(target = "periodo", expression = "java(domain.getPeriodo().getValue())")
    @Mapping(target = "actividadEvaluada", expression = "java(domain.getActividadEvaluada().getValue())")
    @Mapping(target = "porcentaje", expression = "java(domain.getPorcentaje().getValue())")
    @Mapping(target = "nota", expression = "java(domain.getNota().getValue())")
    @Mapping(target = "anulada", expression = "java(domain.isAnulada())")
    @Mapping(target = "cerrada", expression = "java(domain.isCerrada())")
    @Mapping(target = "createdAt", expression = "java(domain.getCreatedAt())")
    @Mapping(target = "updatedAt", expression = "java(domain.getUpdatedAt())")
    CalificacionDto toDto(Calificacion domain);
}

