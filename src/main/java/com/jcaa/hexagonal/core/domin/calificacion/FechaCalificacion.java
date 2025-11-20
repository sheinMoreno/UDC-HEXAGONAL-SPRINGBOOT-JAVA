package co.edu.udec.smoreno.hexagonal.core.domin.calificacion;

import co.edu.udec.smoreno.hexagonal.core.domin.ValueObject;

import java.time.LocalDate;
import java.util.List;

public class FechaCalificacion extends ValueObject {
    
    private final LocalDate value;
    
    public FechaCalificacion(LocalDate value) {
        if (value == null) {
            throw new IllegalArgumentException("La fecha de calificacion no puede ser nula");
        }
        if (value.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de calificacion no puede ser futura");
        }
        this.value = value;
    }
    
    public LocalDate getValue() {
        return value;
    }
    
    @Override
    protected List<Object> getEqualityComponents() {
        return List.of(value);
    }
}

