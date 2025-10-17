package gob.cdc.mastersservice.web.mapper;

import gob.cdc.mastersservice.domain.entity.TipoDocumento;
import gob.cdc.mastersservice.web.dto.TipoDocumentoDto;

import java.time.format.DateTimeFormatter;

public final class TipoDocumentoMapper {
    private static final DateTimeFormatter F = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private TipoDocumentoMapper(){}

    public static TipoDocumentoDto toDto(TipoDocumento e) {
        return new TipoDocumentoDto(
                e.getId(), e.getIdCdc(), e.getTipoMinsa(), e.getDescripcion(),
                e.getEliminado() == null || !e.getEliminado(),
                e.getFechaModificacion() == null ? null : e.getFechaModificacion().format(F)
        );
    }
}