package gob.cdc.mastersservice.web.dto;

public record EnfermedadMetodoDto(
        Integer id,
        Integer idTipoMetodo,
        Integer idEnfermedad,
        String clasificacion,
        boolean activo,
        String updatedAt){}