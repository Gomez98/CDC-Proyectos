package gob.cdc.mastersservice.web.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record EnfermedadMetodoCreateReq(
        @NotNull Integer idTipoMetodo, @NotNull Integer idEnfermedad,
        @Size(max=1) String clasificacion, @NotNull Boolean activo) {}