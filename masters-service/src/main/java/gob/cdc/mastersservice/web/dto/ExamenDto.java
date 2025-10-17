package gob.cdc.mastersservice.web.dto;

public record ExamenDto(
        Integer id,
        String codigo,
        String descripcion,
        Integer idTipoMetodo,
        boolean activo,
        String updatedAt){}