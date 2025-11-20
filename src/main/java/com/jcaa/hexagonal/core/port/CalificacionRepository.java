package co.edu.udec.smoreno.hexagonal.core.port;

import co.edu.udec.smoreno.hexagonal.core.domin.calificacion.AsignaturaId;
import co.edu.udec.smoreno.hexagonal.core.domin.calificacion.Calificacion;
import co.edu.udec.smoreno.hexagonal.core.domin.calificacion.CalificacionId;
import co.edu.udec.smoreno.hexagonal.core.domin.calificacion.EstudianteId;
import co.edu.udec.smoreno.hexagonal.core.domin.calificacion.PeriodoAcademico;

import java.util.List;
import java.util.Optional;

public interface CalificacionRepository {
    
    Calificacion save(Calificacion calificacion);
    
    Optional<Calificacion> findById(CalificacionId id);
    
    void delete(CalificacionId id);
    
    List<Calificacion> findByEstudianteAndAsignaturaAndPeriodo(
            EstudianteId estudianteId,
            AsignaturaId asignaturaId,
            PeriodoAcademico periodo);
}

