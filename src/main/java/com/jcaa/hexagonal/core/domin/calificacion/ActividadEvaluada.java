package co.edu.udec.smoreno.hexagonal.core.domin.calificacion;

import co.edu.udec.smoreno.hexagonal.core.domin.ValueObject;

import java.util.List;

public class ActividadEvaluada extends ValueObject {
    
    private final String value;
    
    public ActividadEvaluada(String rawValue) {
        if (rawValue == null) {
            throw new IllegalArgumentException("La actividad evaluada no puede ser nula");
        }
        String normalized = rawValue.trim();
        if (normalized.length() < 3 || normalized.length() > 50) {
            throw new IllegalArgumentException("La actividad evaluada debe tener entre 3 y 50 caracteres");
        }
        if (!normalized.matches("^[\\p{L}0-9 ]+$")) {
            throw new IllegalArgumentException("La actividad evaluada solo puede contener letras, numeros y espacios");
        }
        this.value = normalized;
    }
    
    public String getValue() {
        return value;
    }
    
    @Override
    protected List<Object> getEqualityComponents() {
        return List.of(value);
    }
}

