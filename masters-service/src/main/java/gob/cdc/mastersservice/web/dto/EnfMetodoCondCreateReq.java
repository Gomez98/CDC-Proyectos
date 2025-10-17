package gob.cdc.mastersservice.web.dto;

import jakarta.validation.constraints.NotNull;

public record EnfMetodoCondCreateReq(@NotNull Integer idEnfermedadMetodo, @NotNull Integer idCondicion, @NotNull Boolean activo){}
