package gob.cdc.maestro.grupo_etnia_service.exception;

public record ApiFieldError(
        String field,
        String message,
        Object rejectedValue
) {}