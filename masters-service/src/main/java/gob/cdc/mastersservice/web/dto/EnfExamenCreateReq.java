package gob.cdc.mastersservice.web.dto;

import jakarta.validation.constraints.NotNull;

public record EnfExamenCreateReq(@NotNull Integer idEnfermedad, @NotNull Integer idExamen, @NotNull Boolean activo) {}
