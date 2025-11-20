-- Tabla de calificaciones
CREATE TABLE calificaciones (
    id UUID PRIMARY KEY,
    fecha DATE NOT NULL,
    estudiante_id UUID NOT NULL,
    docente_id UUID NOT NULL,
    asignatura_id UUID NOT NULL,
    carrera_id UUID NOT NULL,
    universidad_id UUID NOT NULL,
    periodo VARCHAR(20) NOT NULL,
    actividad_evaluada VARCHAR(50) NOT NULL,
    porcentaje NUMERIC(5,2) NOT NULL,
    nota NUMERIC(3,2) NOT NULL,
    anulada BOOLEAN NOT NULL DEFAULT FALSE,
    cerrada BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE,
    anulada_at TIMESTAMP WITH TIME ZONE
);

CREATE INDEX idx_calificaciones_estudiante_asignatura_periodo
    ON calificaciones(estudiante_id, asignatura_id, periodo);

