package co.edu.udec.smoreno.hexagonal.adapter.databases.sql;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CalificacionJpaRepository extends JpaRepository<CalificacionEntity, UUID> {
    
    List<CalificacionEntity> findByEstudianteIdAndAsignaturaIdAndPeriodo(UUID estudianteId,
                                                                         UUID asignaturaId,
                                                                         String periodo);
}

