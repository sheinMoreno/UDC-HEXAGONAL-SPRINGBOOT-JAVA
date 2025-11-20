package co.edu.udec.smoreno.hexagonal.adapter.databases.sql;

import co.edu.udec.smoreno.hexagonal.adapter.databases.sql.mappers.CalificacionEntityMapper;
import co.edu.udec.smoreno.hexagonal.core.domin.calificacion.AsignaturaId;
import co.edu.udec.smoreno.hexagonal.core.domin.calificacion.Calificacion;
import co.edu.udec.smoreno.hexagonal.core.domin.calificacion.CalificacionId;
import co.edu.udec.smoreno.hexagonal.core.domin.calificacion.EstudianteId;
import co.edu.udec.smoreno.hexagonal.core.domin.calificacion.PeriodoAcademico;
import co.edu.udec.smoreno.hexagonal.core.port.CalificacionRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class CalificacionRepositoryImpl implements CalificacionRepository {
    
    private final CalificacionJpaRepository jpaRepository;
    private final CalificacionEntityMapper mapper;
    
    public CalificacionRepositoryImpl(CalificacionJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
        this.mapper = CalificacionEntityMapper.INSTANCE;
    }
    
    @Override
    public Calificacion save(Calificacion calificacion) {
        CalificacionEntity entity;
        if (calificacion.getId() != null && jpaRepository.existsById(calificacion.getId().getValue())) {
            entity = jpaRepository.findById(calificacion.getId().getValue())
                    .orElseThrow(() -> new RuntimeException("Calificacion no encontrada"));
            mapper.updateEntity(calificacion, entity);
        } else {
            entity = mapper.toEntity(calificacion);
        }
        CalificacionEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }
    
    @Override
    public Optional<Calificacion> findById(CalificacionId id) {
        return jpaRepository.findById(id.getValue())
                .map(mapper::toDomain);
    }
    
    @Override
    public void delete(CalificacionId id) {
        jpaRepository.deleteById(id.getValue());
    }
    
    @Override
    public List<Calificacion> findByEstudianteAndAsignaturaAndPeriodo(
            EstudianteId estudianteId,
            AsignaturaId asignaturaId,
            PeriodoAcademico periodo) {
        return jpaRepository.findByEstudianteIdAndAsignaturaIdAndPeriodo(
                        estudianteId.getValue(),
                        asignaturaId.getValue(),
                        periodo.getValue())
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
}

