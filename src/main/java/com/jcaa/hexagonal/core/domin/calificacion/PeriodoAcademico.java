package co.edu.udec.smoreno.hexagonal.core.domin.calificacion;

import co.edu.udec.smoreno.hexagonal.core.domin.ValueObject;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PeriodoAcademico extends ValueObject {
    
    private static final Pattern PATTERN = Pattern.compile("^(\\d{4})-(1|2|intersemestral)$", Pattern.CASE_INSENSITIVE);
    
    private final String value;
    private final int anio;
    private final TipoPeriodo tipoPeriodo;
    
    private enum TipoPeriodo {
        PRIMERO,
        SEGUNDO,
        INTERSEMESTRAL
    }
    
    public PeriodoAcademico(String rawValue) {
        if (rawValue == null) {
            throw new IllegalArgumentException("El periodo academico no puede ser nulo");
        }
        String normalized = rawValue.trim().toLowerCase(Locale.ROOT);
        if (normalized.isEmpty()) {
            throw new IllegalArgumentException("El periodo academico no puede estar vacio");
        }
        
        Matcher matcher = PATTERN.matcher(normalized.replace(" ", "-"));
        if (!matcher.matches()) {
            throw new IllegalArgumentException("Formato de periodo academico invalido. Use por ejemplo 2024-1, 2024-2 o 2024-intersemestral");
        }
        
        this.anio = Integer.parseInt(matcher.group(1));
        String periodo = matcher.group(2);
        if ("1".equals(periodo)) {
            this.tipoPeriodo = TipoPeriodo.PRIMERO;
        } else if ("2".equals(periodo)) {
            this.tipoPeriodo = TipoPeriodo.SEGUNDO;
        } else {
            this.tipoPeriodo = TipoPeriodo.INTERSEMESTRAL;
        }
        
        this.value = this.anio + "-" + periodo;
    }
    
    public String getValue() {
        return value;
    }
    
    public int getAnio() {
        return anio;
    }
    
    public LocalDate getFechaInicio() {
        return switch (tipoPeriodo) {
            case PRIMERO -> LocalDate.of(anio, 1, 1);
            case SEGUNDO -> LocalDate.of(anio, 7, 1);
            case INTERSEMESTRAL -> LocalDate.of(anio, 6, 1);
        };
    }
    
    public LocalDate getFechaFin() {
        return switch (tipoPeriodo) {
            case PRIMERO -> LocalDate.of(anio, 6, 30);
            case SEGUNDO -> LocalDate.of(anio, 12, 31);
            case INTERSEMESTRAL -> LocalDate.of(anio, 7, 31);
        };
    }
    
    public boolean contieneFecha(LocalDate fecha) {
        Objects.requireNonNull(fecha, "La fecha no puede ser nula");
        return !fecha.isBefore(getFechaInicio()) && !fecha.isAfter(getFechaFin());
    }
    
    @Override
    protected List<Object> getEqualityComponents() {
        return List.of(value);
    }
}

