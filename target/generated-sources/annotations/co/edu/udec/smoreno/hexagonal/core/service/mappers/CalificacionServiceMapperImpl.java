package co.edu.udec.smoreno.hexagonal.core.service.mappers;

import co.edu.udec.smoreno.hexagonal.core.domin.calificacion.Calificacion;
import co.edu.udec.smoreno.hexagonal.core.service.dto.CalificacionDto;
import javax.annotation.processing.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-17T16:21:37-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.3 (Oracle Corporation)"
)
public class CalificacionServiceMapperImpl implements CalificacionServiceMapper {

    @Override
    public CalificacionDto toDto(Calificacion domain) {
        if ( domain == null ) {
            return null;
        }

        CalificacionDto.CalificacionDtoBuilder calificacionDto = CalificacionDto.builder();

        calificacionDto.id( domain.getId().getValue() );
        calificacionDto.fecha( domain.getFecha().getValue() );
        calificacionDto.estudianteId( domain.getEstudianteId().getValue() );
        calificacionDto.docenteId( domain.getDocenteId().getValue() );
        calificacionDto.asignaturaId( domain.getAsignaturaId().getValue() );
        calificacionDto.carreraId( domain.getCarreraId().getValue() );
        calificacionDto.universidadId( domain.getUniversidadId().getValue() );
        calificacionDto.periodo( domain.getPeriodo().getValue() );
        calificacionDto.actividadEvaluada( domain.getActividadEvaluada().getValue() );
        calificacionDto.porcentaje( domain.getPorcentaje().getValue() );
        calificacionDto.nota( domain.getNota().getValue() );
        calificacionDto.anulada( domain.isAnulada() );
        calificacionDto.cerrada( domain.isCerrada() );
        calificacionDto.createdAt( domain.getCreatedAt() );
        calificacionDto.updatedAt( domain.getUpdatedAt() );

        return calificacionDto.build();
    }
}
