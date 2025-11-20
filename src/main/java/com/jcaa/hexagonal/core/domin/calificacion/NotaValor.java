package co.edu.udec.smoreno.hexagonal.core.domin.calificacion;

import co.edu.udec.smoreno.hexagonal.core.domin.ValueObject;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class NotaValor extends ValueObject {
    
    private final BigDecimal value;
    
    public NotaValor(BigDecimal value) {
        if (value == null) {
            throw new IllegalArgumentException("La nota no puede ser nula");
        }
        BigDecimal normalized = value.setScale(2, RoundingMode.HALF_UP);
        if (normalized.compareTo(BigDecimal.ZERO) < 0 || normalized.compareTo(new BigDecimal("5.0")) > 0) {
            throw new IllegalArgumentException("La nota debe estar entre 0.0 y 5.0");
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

