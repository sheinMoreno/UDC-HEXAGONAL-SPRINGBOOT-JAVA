package co.edu.udec.smoreno.hexagonal.core.domin.calificacion;

import co.edu.udec.smoreno.hexagonal.core.domin.ValueObject;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class PorcentajeActividad extends ValueObject {
    
    private final BigDecimal value;
    
    public PorcentajeActividad(BigDecimal value) {
        if (value == null) {
            throw new IllegalArgumentException("El porcentaje de la actividad no puede ser nulo");
        }
        BigDecimal normalized = value.setScale(2, RoundingMode.HALF_UP);
        if (normalized.compareTo(BigDecimal.ONE) < 0 || normalized.compareTo(new BigDecimal("100")) > 0) {
            throw new IllegalArgumentException("El porcentaje de la actividad debe estar entre 1 y 100");
        }
        this.value = normalized;
    }
    
    public BigDecimal getValue() {
        return value;
    }
    
    @Override
    protected List<Object> getEqualityComponents() {
        return List.of(value);
    }
}

