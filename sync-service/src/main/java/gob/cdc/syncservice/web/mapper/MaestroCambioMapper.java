package gob.cdc.syncservice.web.mapper;


import gob.cdc.syncservice.domain.entity.MaestroCambio;
import gob.cdc.syncservice.web.dto.MaestroCambioDto;

public final class MaestroCambioMapper {
    private MaestroCambioMapper(){}

    public static MaestroCambioDto toDto(MaestroCambio e) {
        return new MaestroCambioDto(e.getId(), e.getFechaCambio(), e.getVersion());
    }
}
