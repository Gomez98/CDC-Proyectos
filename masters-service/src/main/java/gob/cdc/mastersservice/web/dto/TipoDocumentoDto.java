package gob.cdc.mastersservice.web.dto;

public record TipoDocumentoDto(
        Integer id, Integer idCdc, String tipoMinsa, String descripcion,
        boolean activo, String updatedAt
) {}