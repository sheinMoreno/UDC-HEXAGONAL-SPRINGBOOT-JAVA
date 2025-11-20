package co.edu.udec.smoreno.hexagonal.core.domin.calificacion;

import co.edu.udec.smoreno.hexagonal.core.domin.ValueObject;

import java.util.List;
import java.util.UUID;

public class AsignaturaId extends ValueObject {
    
    private static final UUID EMPTY_UUID = UUID.fromString("00000000-0000-0000-0000-000000000000");
    
    private final UUID value;
    
    public AsignaturaId(UUID value) {
        this.value = requireValid(value);
    }
    
    private static UUID requireValid(UUID value) {
        if (value == null) {
            throw new IllegalArgumentException("El ID de la asignatura no puede ser nulo");
        }
        if (EMPTY_UUID.equals(value)) {
            throw new IllegalArgumentException("El ID de la asignatura no puede estar vacio");
        }
        return value;
    }
    
    public static AsignaturaId from(UUID value) {
        return new AsignaturaId(value);
    }
    
    public UUID getValue() {
        return value;
    }
    
    @Override
    protected List<Object> getEqualityComponents() {
        return List.of(value);
    }
}

