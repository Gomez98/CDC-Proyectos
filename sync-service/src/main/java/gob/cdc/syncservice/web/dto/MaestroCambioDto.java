package gob.cdc.syncservice.web.dto;

import java.time.LocalDateTime;
public record MaestroCambioDto(Long id, LocalDateTime fechaCambio, Integer version) {}
